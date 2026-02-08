package org.example.controller;

import org.example.service.RateService;
import org.example.dto.RateResponse;
import org.springframework.web.bind.annotation.*;


@RestController
public class RateController {

    private final RateService rateService;

    public RateController(RateService rateService) {
        this.rateService = rateService;
    }

    @GetMapping("/rate")
    public RateResponse getRate() {
        return new RateResponse("USDRUB", rateService.getUsdRubRate());
    }
}
