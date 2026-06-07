package com.platformcommons.controller;

import com.platformcommons.dto.CourseResponseDTO;
import com.platformcommons.dto.StudentProfileUpdateDTO;
import com.platformcommons.dto.StudentResponseDTO;
import com.platformcommons.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Student Operations", description = "Endpoints for logged-in students")
public class StudentController {

    private final StudentService studentService;

    @PutMapping("/profile")
    @Operation(summary = "Update own profile (email, mobile, parents, address)")
    public ResponseEntity<StudentResponseDTO> updateProfile(
            Authentication authentication,
            @Valid @RequestBody StudentProfileUpdateDTO dto) {
        String studentCode = authentication.getName();
        return ResponseEntity.ok(studentService.updateProfile(studentCode, dto));
    }

    @GetMapping("/courses")
    @Operation(summary = "View enrolled courses, optionally filtered by topic")
    public ResponseEntity<List<CourseResponseDTO>> getEnrolledCourses(
            Authentication authentication,
            @RequestParam(required = false) String topic) {
        String studentCode = authentication.getName();
        return ResponseEntity.ok(studentService.getEnrolledCourses(studentCode, topic));
    }

    @DeleteMapping("/courses/{courseId}/leave")
    @Operation(summary = "Leave (unenroll from) a course")
    public ResponseEntity<StudentResponseDTO> leaveCourse(
            Authentication authentication,
            @PathVariable Long courseId) {
        String studentCode = authentication.getName();
        return ResponseEntity.ok(studentService.leaveCourse(studentCode, courseId));
    }
}
