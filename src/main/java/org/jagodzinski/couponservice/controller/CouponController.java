package org.jagodzinski.couponservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jagodzinski.couponservice.model.entity.Coupon;
import org.jagodzinski.couponservice.service.CouponService;
import org.jagodzinski.couponservice.model.dto.CreateCouponRequest;
import org.jagodzinski.couponservice.model.dto.UseCouponRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @PostMapping
    public ResponseEntity<Coupon> createCoupon(@Valid @RequestBody CreateCouponRequest request) {
        Coupon coupon = couponService.createCoupon(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(coupon);
    }

    @PostMapping("/use")
    public ResponseEntity<String> useCoupon(@Valid @RequestBody UseCouponRequest request) {
        couponService.useCoupon(request);
        return ResponseEntity.ok("Coupon used successfully");
    }
}
