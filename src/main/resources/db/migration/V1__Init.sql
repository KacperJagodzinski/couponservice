CREATE TABLE coupons (
                         id BIGSERIAL PRIMARY KEY,
                         code VARCHAR(100) UNIQUE NOT NULL,
                         created_at TIMESTAMP NOT NULL,
                         max_uses INT NOT NULL,
                         current_uses INT NOT NULL,
                         country_code VARCHAR(10) NOT NULL
);

CREATE TABLE coupon_usages (
                               id BIGSERIAL PRIMARY KEY,
                               coupon_id BIGINT NOT NULL REFERENCES coupons(id) ON DELETE CASCADE,
                               user_id VARCHAR(100) NOT NULL,
                               used_at TIMESTAMP NOT NULL,
                               CONSTRAINT unique_coupon_user UNIQUE (coupon_id, user_id)
);