package com.platformcommons.dto;

import com.platformcommons.constants.AppConstants;
import com.platformcommons.entity.AddressType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressDTO {
    private Long id;

    @NotBlank(message = AppConstants.ValidationMessages.ADDRESS_LINE_REQUIRED)
    private String addressLine;

    @NotBlank(message = AppConstants.ValidationMessages.CITY_REQUIRED)
    private String city;

    @NotBlank(message = AppConstants.ValidationMessages.STATE_REQUIRED)
    private String state;

    @NotBlank(message = AppConstants.ValidationMessages.PINCODE_REQUIRED)
    private String pincode;

    @NotNull(message = AppConstants.ValidationMessages.ADDRESS_TYPE_REQUIRED)
    private AddressType addressType;
}