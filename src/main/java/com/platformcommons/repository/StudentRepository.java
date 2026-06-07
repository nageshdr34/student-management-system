package com.platformcommons.repository;

import com.platformcommons.constants.AppConstants;
import com.platformcommons.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameContainingIgnoreCase(String name);

    Optional<Student> findByStudentCode(String studentCode);

    boolean existsByStudentCode(String studentCode);

    boolean existsByEmail(String email);

    @Query(AppConstants.Queries.FIND_STUDENTS_BY_COURSE_ID)
    List<Student> findByCourseId(@Param("courseId") Long courseId);
}