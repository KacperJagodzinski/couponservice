package org.jagodzinski.couponservice.exception;

public class CouponInvalidCountryException extends RuntimeException {
    public CouponInvalidCountryException(String code, String country) {
        super("Coupon with code '" + code + "' cannot be used from country: " + country);
    }
}
