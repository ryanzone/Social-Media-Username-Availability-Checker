import java.util.HashMap;

/**
 * APIRateLimiter implements token bucket rate limiting.
 */
public class APIRateLimiter {

    static class TokenBucket {

        int tokens;
        int maxTokens;
        long lastRefillTime;
        int refillRate;

        public TokenBucket(int maxTokens, int refillRate) {
            this.maxTokens = maxTokens;
            this.tokens = maxTokens;
            this.refillRate = refillRate;
            this.lastRefillTime = System.currentTimeMillis();
        }

        public synchronized boolean allowRequest() {

            refill();

            if (tokens > 0) {
                tokens--;
                return true;
            }

            return false;
        }

        private void refill() {

            long now = System.currentTimeMillis();

            long seconds = (now - lastRefillTime) / 1000;

            int refillTokens = (int) seconds * refillRate;

            if (refillTokens > 0) {
                tokens = Math.min(maxTokens, tokens + refillTokens);
                lastRefillTime = now;
            }
        }
    }

    private HashMap<String, TokenBucket> clients = new HashMap<>();

    /**
     * Check rate limit for client.
     */
    public boolean checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket(1000, 1));

        return clients.get(clientId).allowRequest();
    }

    public static void main(String[] args) {

        APIRateLimiter limiter = new APIRateLimiter();

        for (int i = 0; i < 5; i++) {

            boolean allowed = limiter.checkRateLimit("abc123");

            System.out.println("Request " + (i + 1) + ": " + (allowed ? "Allowed" : "Denied"));
        }
    }
}