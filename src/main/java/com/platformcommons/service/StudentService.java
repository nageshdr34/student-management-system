package com.platformcommons.service;

import com.platformcommons.constants.AppConstants;
import com.platformcommons.dto.AddressDTO;
import com.platformcommons.dto.CourseResponseDTO;
import com.platformcommons.dto.StudentProfileUpdateDTO;
import com.platformcommons.dto.StudentRequestDTO;
import com.platformcommons.dto.StudentResponseDTO;
import com.platformcommons.entity.Address;
import com.platformcommons.entity.Course;
import com.platformcommons.entity.Student;
import com.platformcommons.exception.ResourceNotFoundException;
import com.platformcommons.repository.CourseRepository;
import com.platformcommons.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentResponseDTO admitStudent(StudentRequestDTO dto) {
        if (studentRepository.existsByStudentCode(dto.getStudentCode())) {
            throw new IllegalArgumentException(AppConstants.ErrorMessages.STUDENT_CODE_EXISTS + dto.getStudentCode());
        }

        Student student = Student.builder()
                .name(dto.getName())
                .dateOfBirth(dto.getDateOfBirth())
                .gender(dto.getGender())
                .studentCode(dto.getStudentCode())
                .build();

        if (dto.getAddresses() != null) {
            List<Address> addresses = dto.getAddresses().stream()
                    .map(a -> mapToAddressEntity(a, student))
                    .toList();
            student.getAddresses().addAll(addresses);
        }

        return mapToResponseDTO(studentRepository.save(student));
    }

    public StudentResponseDTO assignCourse(Long studentId, Long courseId) {
        Student student = findStudentById(studentId);
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.ErrorMessages.COURSE_NOT_FOUND_BY_ID + courseId));

        student.getCourses().add(course);
        return mapToResponseDTO(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<StudentResponseDTO> searchByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name)
                .stream().map(this::mapToResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getStudentsByCourse(Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException(AppConstants.ErrorMessages.COURSE_NOT_FOUND_BY_ID + courseId);
        }
        return studentRepository.findByCourseId(courseId)
                .stream().map(this::mapToResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream().map(this::mapToResponseDTO).toList();
    }

    public StudentResponseDTO updateProfile(String studentCode, StudentProfileUpdateDTO dto) {
        Student student = studentRepository.findByStudentCode(studentCode)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.ErrorMessages.STUDENT_NOT_FOUND_BY_CODE + studentCode));

        if (dto.getEmail() != null) {
            if (!dto.getEmail().equals(student.getEmail()) && studentRepository.existsByEmail(dto.getEmail())) {
                throw new IllegalArgumentException(AppConstants.ErrorMessages.EMAIL_ALREADY_IN_USE);
            }
            student.setEmail(dto.getEmail());
        }
        if (dto.getMobileNumber() != null) student.setMobileNumber(dto.getMobileNumber());
        if (dto.getFatherName() != null) student.setFatherName(dto.getFatherName());
        if (dto.getMotherName() != null) student.setMotherName(dto.getMotherName());

        if (dto.getAddresses() != null && !dto.getAddresses().isEmpty()) {
            student.getAddresses().clear();
            dto.getAddresses().forEach(a -> student.getAddresses().add(mapToAddressEntity(a, student)));
        }

        return mapToResponseDTO(studentRepository.save(student));
    }

    public StudentResponseDTO leaveCourse(String studentCode, Long courseId) {
        Student student = studentRepository.findByStudentCode(studentCode)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.ErrorMessages.STUDENT_NOT_FOUND_BY_CODE + studentCode));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.ErrorMessages.COURSE_NOT_FOUND_BY_ID + courseId));

        student.getCourses().remove(course);
        return mapToResponseDTO(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getEnrolledCourses(String studentCode, String topic) {
        Student student = studentRepository.findByStudentCode(studentCode)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.ErrorMessages.STUDENT_NOT_FOUND_BY_CODE + studentCode));

        return student.getCourses().stream()
                .filter(c -> topic == null || (c.getTopics() != null && c.getTopics().toLowerCase().contains(topic.toLowerCase())))
                .map(this::mapToCourseResponseDTO)
                .toList();
    }

    public StudentResponseDTO mapToResponseDTO(Student student) {
        List<AddressDTO> addressDTOs = student.getAddresses().stream()
                .map(a -> AddressDTO.builder()
                        .id(a.getId())
                        .addressLine(a.getAddressLine())
                        .city(a.getCity())
                        .state(a.getState())
                        .pincode(a.getPincode())
                        .addressType(a.getAddressType())
                        .build())
                .toList();

        return StudentResponseDTO.builder()
                .id(student.getId())
                .name(student.getName())
                .dateOfBirth(student.getDateOfBirth())
                .gender(student.getGender())
                .studentCode(student.getStudentCode())
                .email(student.getEmail())
                .mobileNumber(student.getMobileNumber())
                .fatherName(student.getFatherName())
                .motherName(student.getMotherName())
                .addresses(addressDTOs)
                .courses(student.getCourses().stream()
                        .map(this::mapToCourseResponseDTO)
                        .collect(Collectors.toSet()))
                .build();
    }

    private CourseResponseDTO mapToCourseResponseDTO(Course course) {
        return CourseResponseDTO.builder()
                .id(course.getId())
                .courseName(course.getCourseName())
                .description(course.getDescription())
                .courseType(course.getCourseType())
                .duration(course.getDuration())
                .topics(course.getTopics())
                .build();
    }

    private Address mapToAddressEntity(AddressDTO dto, Student student) {
        return Address.builder()
                .addressLine(dto.getAddressLine())
                .city(dto.getCity())
                .state(dto.getState())
                .pincode(dto.getPincode())
                .addressType(dto.getAddressType())
                .student(student)
                .build();
    }

    private Student findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.ErrorMessages.STUDENT_NOT_FOUND_BY_ID + id));
    }
}