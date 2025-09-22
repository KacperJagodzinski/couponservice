package org.jagodzinski.couponservice.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateCouponRequest {
    @NotBlank
    private String code;

    @Min(1)
    private int maxUses;

    @NotBlank
    private String countryCode;
}
