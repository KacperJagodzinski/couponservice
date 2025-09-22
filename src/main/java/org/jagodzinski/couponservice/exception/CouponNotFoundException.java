package org.jagodzinski.couponservice.exception;


public class CouponNotFoundException extends RuntimeException {
    public CouponNotFoundException(String code) {
        super("Coupon with code '" + code + "' was not found");
    }
}
