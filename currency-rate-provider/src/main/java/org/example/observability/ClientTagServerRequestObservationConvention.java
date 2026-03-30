package org.example.observability;

import io.micrometer.common.KeyValues;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.server.observation.DefaultServerRequestObservationConvention;
import org.springframework.http.server.observation.ServerRequestObservationContext;
import org.springframework.stereotype.Component;

@Component
public class ClientTagServerRequestObservationConvention extends DefaultServerRequestObservationConvention {

    @Override
    public KeyValues getLowCardinalityKeyValues(ServerRequestObservationContext context) {
        return super.getLowCardinalityKeyValues(context).and(clientKey(context));
    }

    private static KeyValues clientKey(ServerRequestObservationContext context) {
        if (!(context.getCarrier() instanceof HttpServletRequest)) {
            return KeyValues.empty();
        }
        HttpServletRequest request = (HttpServletRequest) context.getCarrier();
        String forwarded = request.getHeader("X-Forwarded-For");
        String client = (forwarded != null && !forwarded.isBlank())
                ? forwarded.split(",")[0].trim()
                : String.valueOf(request.getRemoteAddr());
        return KeyValues.of("client", client);
    }
}
