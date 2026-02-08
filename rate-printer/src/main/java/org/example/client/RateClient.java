package org.example.client;
import org.example.dto.RateResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RateClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${rate.provider.url}")
    private String providerUrl;

    @Scheduled(fixedRate = 5000)
    public void getRate() {
        try {
        RateResponse response =  restTemplate.getForObject(
                providerUrl,
                RateResponse.class
        );
            System.out.println(
                    response.currency() + " = " + response.rate()
            );
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }
}
