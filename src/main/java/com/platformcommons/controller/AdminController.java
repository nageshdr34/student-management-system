package com.platformcommons.controller;

import com.platformcommons.dto.CourseRequestDTO;
import com.platformcommons.dto.CourseResponseDTO;
import com.platformcommons.dto.StudentRequestDTO;
import com.platformcommons.dto.StudentResponseDTO;
import com.platformcommons.service.CourseService;
import com.platformcommons.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Admin Operations", description = "Endpoints accessible only by Admin")
public class AdminController {

    private final StudentService studentService;
    private final CourseService courseService;

    @PostMapping("/students")
    @Operation(summary = "Admit a new student")
    public ResponseEntity<StudentResponseDTO> admitStudent(@Valid @RequestBody StudentRequestDTO dto) {
        return new ResponseEntity<>(studentService.admitStudent(dto), HttpStatus.CREATED);
    }

    @GetMapping("/students")
    @Operation(summary = "Get all students")
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/students/search")
    @Operation(summary = "Search students by name")
    public ResponseEntity<List<StudentResponseDTO>> searchStudents(@RequestParam String name) {
        return ResponseEntity.ok(studentService.searchByName(name));
    }

    @GetMapping("/students/by-course/{courseId}")
    @Operation(summary = "Get all students enrolled in a particular course")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.getStudentsByCourse(courseId));
    }

    @PostMapping("/students/{studentId}/courses/{courseId}")
    @Operation(summary = "Assign a course to a student")
    public ResponseEntity<StudentResponseDTO> assignCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.assignCourse(studentId, courseId));
    }

    @PostMapping("/courses")
    @Operation(summary = "Create a new course")
    public ResponseEntity<CourseResponseDTO> createCourse(@Valid @RequestBody CourseRequestDTO dto) {
        return new ResponseEntity<>(courseService.createCourse(dto), HttpStatus.CREATED);
    }

    @PutMapping("/courses/{courseId}")
    @Operation(summary = "Update an existing course")
    public ResponseEntity<CourseResponseDTO> updateCourse(
            @PathVariable Long courseId,
            @Valid @RequestBody CourseRequestDTO dto) {
        return ResponseEntity.ok(courseService.updateCourse(courseId, dto));
    }

    @GetMapping("/courses")
    @Operation(summary = "Get all courses")
    public ResponseEntity<List<CourseResponseDTO>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/courses/{courseId}")
    @Operation(summary = "Get course by ID")
    public ResponseEntity<CourseResponseDTO> getCourseById(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.getCourseById(courseId));
    }
}