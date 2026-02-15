package org.example.client;
import org.example.dto.RateResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RateClient {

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
            System.out.println(
                    response.currency() + " = " + response.rate() + " (from port " + response.port() + ")"
            );
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }
}
