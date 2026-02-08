package org.example.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class RateService {

    private final Random random = new Random();

    public int getUsdRubRate() {
        return random.nextInt();
    }
}
