package com.platformcommons.service;

import com.platformcommons.constants.AppConstants;
import com.platformcommons.dto.AuthDTO;
import com.platformcommons.entity.Student;
import com.platformcommons.repository.StudentRepository;
import com.platformcommons.security.JWTUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final StudentRepository studentRepository;
    private final JWTUtils jwtUtils;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:Admin@123}")
    private String adminPassword;

    public AuthDTO.AuthResponse adminLogin(AuthDTO.AdminLoginRequest request) {
        if (!adminUsername.equals(request.getUsername()) || !adminPassword.equals(request.getPassword())) {
            throw new IllegalArgumentException(AppConstants.ErrorMessages.INVALID_CREDENTIALS);
        }
        String token = jwtUtils.generateToken(adminUsername, AppConstants.Roles.ADMIN);
        return new AuthDTO.AuthResponse(token, AppConstants.Roles.ADMIN, AppConstants.SuccessMessages.ADMIN_LOGIN_SUCCESS);
    }

    public AuthDTO.AuthResponse studentLogin(AuthDTO.StudentLoginRequest request) {
        Student student = studentRepository.findByStudentCode(request.getStudentCode())
                .orElseThrow(() -> new IllegalArgumentException(AppConstants.ErrorMessages.INVALID_STUDENT_CREDENTIALS));

        LocalDate dob;
        try {
            dob = LocalDate.parse(request.getDateOfBirth());
        } catch (Exception e) {
            throw new IllegalArgumentException(AppConstants.ErrorMessages.INVALID_DATE_FORMAT);
        }

        if (!student.getDateOfBirth().equals(dob)) {
            throw new IllegalArgumentException(AppConstants.ErrorMessages.INVALID_STUDENT_CREDENTIALS);
        }

        String token = jwtUtils.generateToken(student.getStudentCode(), AppConstants.Roles.STUDENT);
        return new AuthDTO.AuthResponse(token, AppConstants.Roles.STUDENT, AppConstants.SuccessMessages.STUDENT_LOGIN_SUCCESS);
    }
}