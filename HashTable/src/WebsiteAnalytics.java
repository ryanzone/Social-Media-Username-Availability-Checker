import java.util.*;

/**
 * WebsiteAnalytics processes real-time page view events.
 */
public class WebsiteAnalytics {

    private HashMap<String, Integer> pageViews = new HashMap<>();

    private HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();

    private HashMap<String, Integer> trafficSources = new HashMap<>();

    /**
     * Process page view event.
     */
    public void processEvent(String url, String userId, String source) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        uniqueVisitors.computeIfAbsent(url, k -> new HashSet<>()).add(userId);

        trafficSources.put(source, trafficSources.getOrDefault(source, 0) + 1);
    }

    /**
     * Display dashboard.
     */
    public void getDashboard() {

        System.out.println("Top Pages:");

        pageViews.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(10)
                .forEach(e -> {
                    String url = e.getKey();
                    int views = e.getValue();
                    int unique = uniqueVisitors.get(url).size();

                    System.out.println(url + " - " + views + " views (" + unique + " unique)");
                });

        System.out.println("\nTraffic Sources:");

        int total = trafficSources.values().stream().mapToInt(i -> i).sum();

        for (String src : trafficSources.keySet()) {

            double percent = trafficSources.get(src) * 100.0 / total;

            System.out.println(src + ": " + percent + "%");
        }
    }

    public static void main(String[] args) {

        WebsiteAnalytics analytics = new WebsiteAnalytics();

        analytics.processEvent("/article/breaking-news", "user1", "google");
        analytics.processEvent("/article/breaking-news", "user2", "facebook");
        analytics.processEvent("/sports/championship", "user3", "direct");

        analytics.getDashboard();
    }
}