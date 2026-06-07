package com.platformcommons.repository;

import com.platformcommons.constants.AppConstants;
import com.platformcommons.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCourseNameContainingIgnoreCase(String name);

    @Query(AppConstants.Queries.FIND_COURSES_BY_TOPIC)
    List<Course> findByTopicContaining(@Param("topic") String topic);

    @Query(AppConstants.Queries.FIND_COURSES_BY_STUDENT_ID)
    List<Course> findByStudentId(@Param("studentId") Long studentId);
}