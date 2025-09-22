package org.jagodzinski.couponservice.exception;

public class CouponLimitReachedException extends RuntimeException {
    public CouponLimitReachedException(String code) {
        super("Coupon with code '" + code + "' has reached its maximum number of uses");
    }
}
