package com.platformcommons.service;

import com.platformcommons.dto.StudentRequestDTO;
import com.platformcommons.dto.StudentResponseDTO;
import com.platformcommons.entity.Student;
import com.platformcommons.exception.ResourceNotFoundException;
import com.platformcommons.repository.CourseRepository;
import com.platformcommons.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    private Student sampleStudent;

    @BeforeEach
    void setUp() {
        sampleStudent = Student.builder()
                .id(1L)
                .name("Nagesh Kumar")
                .dateOfBirth(LocalDate.of(2000, 1, 15))
                .gender("Male")
                .studentCode("STU001")
                .build();
    }

    @Test
    void admitStudent_shouldSaveAndReturnStudent() {
        StudentRequestDTO dto = new StudentRequestDTO(
                "Nagesh Kumar", LocalDate.of(2000, 1, 15), "Male", "STU001", null
        );

        when(studentRepository.existsByStudentCode("STU001")).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(sampleStudent);

        StudentResponseDTO result = studentService.admitStudent(dto);

        assertNotNull(result);
        assertEquals("Nagesh Kumar", result.getName());
        assertEquals("STU001", result.getStudentCode());
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void admitStudent_shouldThrowWhenDuplicateStudentCode() {
        StudentRequestDTO dto = new StudentRequestDTO(
                "Another Student", LocalDate.of(2001, 5, 10), "Female", "STU001", null
        );

        when(studentRepository.existsByStudentCode("STU001")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> studentService.admitStudent(dto));
        verify(studentRepository, never()).save(any());
    }

    @Test
    void searchByName_shouldReturnMatchingStudents() {
        when(studentRepository.findByNameContainingIgnoreCase("nagesh"))
                .thenReturn(List.of(sampleStudent));

        List<StudentResponseDTO> results = studentService.searchByName("nagesh");

        assertEquals(1, results.size());
        assertEquals("Nagesh Kumar", results.get(0).getName());
    }

    @Test
    void getStudentsByCourse_shouldThrowWhenCourseNotFound() {
        when(courseRepository.existsById(99L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> studentService.getStudentsByCourse(99L));
    }

    @Test
    void leaveCourse_shouldThrowWhenStudentNotFound() {
        when(studentRepository.findByStudentCode("INVALID")).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> studentService.leaveCourse("INVALID", 1L));
    }
}