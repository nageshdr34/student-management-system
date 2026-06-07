package com.platformcommons.service;

import com.platformcommons.constants.AppConstants;
import com.platformcommons.dto.CourseRequestDTO;
import com.platformcommons.dto.CourseResponseDTO;
import com.platformcommons.entity.Course;
import com.platformcommons.exception.ResourceNotFoundException;
import com.platformcommons.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseResponseDTO createCourse(CourseRequestDTO dto) {
        Course course = Course.builder()
                .courseName(dto.getCourseName())
                .description(dto.getDescription())
                .courseType(dto.getCourseType())
                .duration(dto.getDuration())
                .topics(dto.getTopics())
                .build();
        return mapToDTO(courseRepository.save(course));
    }

    public CourseResponseDTO updateCourse(Long courseId, CourseRequestDTO dto) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.ErrorMessages.COURSE_NOT_FOUND_BY_ID + courseId));
        course.setCourseName(dto.getCourseName());
        course.setDescription(dto.getDescription());
        course.setCourseType(dto.getCourseType());
        course.setDuration(dto.getDuration());
        course.setTopics(dto.getTopics());
        return mapToDTO(courseRepository.save(course));
    }

    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getAllCourses() {
        return courseRepository.findAll().stream().map(this::mapToDTO).toList();
    }

    @Transactional(readOnly = true)
    public CourseResponseDTO getCourseById(Long id) {
        return mapToDTO(courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.ErrorMessages.COURSE_NOT_FOUND_BY_ID + id)));
    }

    @Transactional(readOnly = true)
    public List<CourseResponseDTO> searchByTopic(String topic) {
        return courseRepository.findByTopicContaining(topic)
                .stream().map(this::mapToDTO).toList();
    }

    private CourseResponseDTO mapToDTO(Course course) {
        return CourseResponseDTO.builder()
                .id(course.getId())
                .courseName(course.getCourseName())
                .description(course.getDescription())
                .courseType(course.getCourseType())
                .duration(course.getDuration())
                .topics(course.getTopics())
                .build();
    }
}