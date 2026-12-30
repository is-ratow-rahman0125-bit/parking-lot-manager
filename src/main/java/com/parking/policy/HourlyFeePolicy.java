package com.parking.policy;

import java.time.Duration;

public class HourlyFeePolicy implements FeePolicy {
    private final double ratePerHour;

    public HourlyFeePolicy(double ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    @Override
    public double calculate(Duration duration) {
        // Any started hour counts, with a minimum of one hour
        double hours = Math.max(1, Math.ceil(duration.toMinutes() / 60.0));
        return hours * ratePerHour;
    }
}