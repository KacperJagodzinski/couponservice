package org.jagodzinski.couponservice.exception;

public class CouponAlreadyUsedByUserException extends RuntimeException {
    public CouponAlreadyUsedByUserException(String userId) {
        super("User with id '" + userId + "' has already used this coupon");
    }
}
