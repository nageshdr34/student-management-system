package com.platformcommons.dto;

import com.platformcommons.constants.AppConstants;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseRequestDTO {

    @NotBlank(message = AppConstants.ValidationMessages.COURSE_NAME_REQUIRED)
    private String courseName;

    private String description;

    private String courseType;

    private String duration;

    private String topics;
}