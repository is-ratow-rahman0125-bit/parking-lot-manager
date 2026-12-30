package com.parking.policy;

import java.time.Duration;

public class FlatRateFeePolicy implements FeePolicy {
    private final double amount;

    public FlatRateFeePolicy(double amount) {
        this.amount = amount;
    }

    @Override
    public double calculate(Duration duration) {
        return amount;
    }
}