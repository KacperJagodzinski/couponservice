package org.jagodzinski.couponservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jagodzinski.couponservice.exception.*;
import org.jagodzinski.couponservice.geolocation.GeoLocationClient;
import org.jagodzinski.couponservice.model.dto.UseCouponRequest;
import org.jagodzinski.couponservice.repository.CouponUsageRepository;
import org.jagodzinski.couponservice.model.dto.CreateCouponRequest;
import org.jagodzinski.couponservice.model.entity.Coupon;
import org.jagodzinski.couponservice.model.entity.CouponUsage;
import org.jagodzinski.couponservice.repository.CouponRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;
    private final CouponUsageRepository couponUsageRepository;
    private final GeoLocationClient geoLocationClient;

    @Transactional
    public Coupon createCoupon(CreateCouponRequest request) {
        String normalizedCode = request.getCode().toLowerCase();
        if (couponRepository.findByCodeIgnoreCase(normalizedCode).isPresent()) {
            throw new CouponAlreadyExistsException(request.getCode());
        }

        Coupon coupon = Coupon.builder()
                .code(normalizedCode)
                .createdAt(LocalDateTime.now())
                .maxUses(request.getMaxUses())
                .currentUses(0)
                .countryCode(request.getCountryCode().toUpperCase())
                .build();

        return couponRepository.save(coupon);
    }

    @Transactional
    public void useCoupon(UseCouponRequest request) {
        Coupon coupon = couponRepository.findByCodeIgnoreCase(request.getCode())
                .orElseThrow(() -> new CouponNotFoundException(request.getCode()));

        if (coupon.getCurrentUses() >= coupon.getMaxUses()) {
            throw new CouponLimitReachedException(request.getCode());
        }

        String userCountry = geoLocationClient.resolveCountry(request.getIpAddress());
        if (!coupon.getCountryCode().equalsIgnoreCase(userCountry)) {
            throw new CouponInvalidCountryException(request.getCode(), userCountry);
        }

        if (couponUsageRepository.existsByCouponAndUserId(coupon, request.getUserId())) {
            throw new CouponAlreadyUsedByUserException(request.getUserId());
        }

        coupon.setCurrentUses(coupon.getCurrentUses() + 1);
        couponRepository.save(coupon);

        couponUsageRepository.save(CouponUsage.builder()
                .coupon(coupon)
                .userId(request.getUserId())
                .usedAt(LocalDateTime.now())
                .build());
    }
}
