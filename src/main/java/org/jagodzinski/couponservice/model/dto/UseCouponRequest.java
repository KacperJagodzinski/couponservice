package org.jagodzinski.couponservice.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UseCouponRequest {
    @NotBlank
    private String code;

    @NotBlank
    private String userId;

    @NotBlank
    private String ipAddress;
}
