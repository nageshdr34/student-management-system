package com.platformcommons.dto;

import com.platformcommons.constants.AppConstants;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

public class AuthDTO {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AdminLoginRequest {
        @NotBlank
        private String username;

        @NotBlank
        private String password;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StudentLoginRequest {
        @NotBlank(message = AppConstants.ValidationMessages.STUDENT_CODE_REQUIRED)
        private String studentCode;

        @NotBlank(message = AppConstants.ValidationMessages.DOB_FORMAT_REQUIRED)
        private String dateOfBirth;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class AuthResponse {
        private String token;
        private String role;
        private String message;
    }
}