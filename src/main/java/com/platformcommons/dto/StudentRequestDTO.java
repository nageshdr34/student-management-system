package com.platformcommons.dto;

import com.platformcommons.constants.AppConstants;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentRequestDTO {

    @NotBlank(message = AppConstants.ValidationMessages.NAME_REQUIRED)
    private String name;

    @NotNull(message = AppConstants.ValidationMessages.DOB_REQUIRED)
    private LocalDate dateOfBirth;

    @NotBlank(message = AppConstants.ValidationMessages.GENDER_REQUIRED)
    private String gender;

    @NotBlank(message = AppConstants.ValidationMessages.STUDENT_CODE_REQUIRED)
    private String studentCode;

    @Valid
    private List<AddressDTO> addresses;
}