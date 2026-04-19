package org.example.client;

import org.example.dto.RateResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RateClient {

    private static final Logger log = LoggerFactory.getLogger(RateClient.class);

    private final RestTemplate restTemplate;

    public RateClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Scheduled(fixedRate = 5000)
    public void getRate() {
        try {
            RateResponse response = restTemplate.getForObject(
                    "http://currency-rate-provider/rate",
                    RateResponse.class
            );
            log.info("{} = {} (from port {})", response.currency(), response.rate(), response.port());
        } catch (Exception e) {
            log.warn("ошибка: {}", e.getMessage());
        }
    }
}
