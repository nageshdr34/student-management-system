package com.platformcommons.dto;

import jakarta.validation.Valid;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentProfileUpdateDTO {
    private String email;
    private String mobileNumber;
    private String fatherName;
    private String motherName;

    @Valid
    private List<AddressDTO> addresses;
}
