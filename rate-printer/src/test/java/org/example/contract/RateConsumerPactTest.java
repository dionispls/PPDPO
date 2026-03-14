package org.example.contract;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactBuilder;
import au.com.dius.pact.consumer.dsl.PactDslJsonBody;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import org.example.dto.RateResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "currency-rate-provider")
class RateConsumerPactTest {

    @Pact(consumer = "rate-printer")
    public V4Pact pact(PactBuilder builder) {
        PactDslJsonBody body = new PactDslJsonBody()
                .stringType("currency", "USDRUB")
                .integerType("rate", 90)
                .integerType("port", 8080);

        return builder
                .usingLegacyDsl()
                .given("rate exists")
                .uponReceiving("a request for USD/RUB rate")
                .path("/rate")
                .method("GET")
                .willRespondWith()
                .status(200)
                .headers(Map.of("Content-Type", "application/json"))
                .body(body)
                .toPact(V4Pact.class);
    }

    @Test
    @PactTestFor(pactMethod = "pact")
    void shouldGetRate(MockServer mockServer) {
        RestTemplate restTemplate = new RestTemplate();

        RateResponse response = restTemplate.getForObject(
                mockServer.getUrl() + "/rate",
                RateResponse.class
        );

        assertNotNull(response);
        assertEquals("USDRUB", response.currency());
    }
}