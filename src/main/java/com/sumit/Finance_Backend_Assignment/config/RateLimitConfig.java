package com.sumit.Finance_Backend_Assignment.config;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;

import java.time.Duration;
import java.time.Duration;
public class RateLimitConfig {
    public static Bucket createBucket() {
        return Bucket.builder()
                .addLimit(Bandwidth.classic(2, Refill.intervally(2, Duration.ofMinutes(1))))
                .build();
    }
}
