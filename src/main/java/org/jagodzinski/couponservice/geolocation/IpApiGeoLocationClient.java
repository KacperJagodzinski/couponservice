package org.jagodzinski.couponservice.geolocation;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@Component
@ConditionalOnProperty(name = "app.geolocation.provider", havingValue = "ipapi", matchIfMissing = true)
public class IpApiGeoLocationClient implements GeoLocationClient {

    private static final String API_URL = "https://ipapi.co/{ip}/json/";

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String resolveCountry(String ipAddress) {
        String url = UriComponentsBuilder.fromUriString(API_URL)
                .buildAndExpand(ipAddress)
                .toUriString();

        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        if (response != null && response.containsKey("country")) {
            return (String) response.get("country");
        }

        throw new RuntimeException("Unable to resolve country for IP: " + ipAddress);
    }
}
