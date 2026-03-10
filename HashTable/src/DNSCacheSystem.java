import java.util.*;

/**
 * DNSCacheSystem simulates a DNS resolver cache with TTL expiration and LRU eviction.
 */
public class DNSCacheSystem {

    /**
     * DNS Entry storing domain mapping and expiry.
     */
    static class DNSEntry {
        String domain;
        String ip;
        long expiryTime;

        public DNSEntry(String domain, String ip, int ttlSeconds) {
            this.domain = domain;
            this.ip = ip;
            this.expiryTime = System.currentTimeMillis() + ttlSeconds * 1000L;
        }

        public boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }

    private final int capacity;
    private int hits = 0;
    private int misses = 0;

    /** LRU cache */
    private LinkedHashMap<String, DNSEntry> cache;

    public DNSCacheSystem(int capacity) {
        this.capacity = capacity;

        cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, DNSEntry> eldest) {
                return size() > DNSCacheSystem.this.capacity;
            }
        };
    }

    /**
     * Resolve domain using cache.
     */
    public synchronized String resolve(String domain) {

        if (cache.containsKey(domain)) {
            DNSEntry entry = cache.get(domain);

            if (!entry.isExpired()) {
                hits++;
                System.out.println("Cache HIT → " + entry.ip);
                return entry.ip;
            }

            cache.remove(domain);
        }

        misses++;

        String ip = queryUpstreamDNS(domain);

        cache.put(domain, new DNSEntry(domain, ip, 300));

        System.out.println("Cache MISS → Query upstream → " + ip);

        return ip;
    }

    /**
     * Simulated upstream DNS query.
     */
    private String queryUpstreamDNS(String domain) {
        return "172.217.14." + new Random().nextInt(255);
    }

    public void getCacheStats() {
        int total = hits + misses;
        double rate = (total == 0) ? 0 : (hits * 100.0 / total);

        System.out.println("Hit Rate: " + rate + "%");
    }

    public static void main(String[] args) {

        DNSCacheSystem dns = new DNSCacheSystem(5);

        dns.resolve("google.com");
        dns.resolve("google.com");
        dns.resolve("facebook.com");

        dns.getCacheStats();
    }
}