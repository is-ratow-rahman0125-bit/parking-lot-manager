package com.parking.policy;

import java.time.Duration;

@FunctionalInterface
public interface FeePolicy {
    double calculate(Duration duration);
}