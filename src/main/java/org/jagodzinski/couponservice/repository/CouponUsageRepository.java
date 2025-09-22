package org.jagodzinski.couponservice.repository;

import org.jagodzinski.couponservice.model.entity.Coupon;
import org.jagodzinski.couponservice.model.entity.CouponUsage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponUsageRepository extends JpaRepository<CouponUsage, Long> {
    boolean existsByCouponAndUserId(Coupon coupon, String userId);
}
