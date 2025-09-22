package org.jagodzinski.couponservice.geolocation;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.geolocation.provider", havingValue = "mock", matchIfMissing = true)
public class MockGeoLocationClient implements GeoLocationClient {

    @Override
    public String resolveCountry(String ipAddress) {
        if ("127.0.0.1".equals(ipAddress) || "0:0:0:0:0:0:0:1".equals(ipAddress)) {
            return "PL";
        }
        if (ipAddress.startsWith("192.")) {
            return "DE";
        }
        if (ipAddress.startsWith("172.")) {
            return "US";
        }
        return "PL";
    }
}
