package cn.selibert.dataCollector.client.conf;

import com.google.common.util.concurrent.RateLimiter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Component
public class NexusRateLimiter {

    private final RateLimiter rateLimiter = RateLimiter.create(0.5);
    private final AtomicInteger consecutiveErrors = new AtomicInteger(0);

    public void acquire(){
        rateLimiter.acquire();
    }

    public void onSuccess(){
        consecutiveErrors.set(0);
    }

    public void onRateLimitHit(){
        int errors = consecutiveErrors.incrementAndGet();
        double newRate = Math.max(rateLimiter.getRate() / 2, 0.1);
        rateLimiter.setRate(newRate);
        log.warn("GraphQL 疑似触发限流（连续第{}次），速率调整为 {}/秒", errors, newRate);
    }
}
