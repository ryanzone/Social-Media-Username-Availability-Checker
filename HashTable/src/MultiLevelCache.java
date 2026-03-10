import java.util.*;

/**
 * MultiLevelCache simulates L1, L2, and L3 cache layers.
 */
public class MultiLevelCache {

    static class Video {
        String id;
        String data;

        Video(String id, String data) {
            this.id = id;
            this.data = data;
        }
    }

    private LinkedHashMap<String, Video> L1;

    private HashMap<String, Video> L2 = new HashMap<>();

    private HashMap<String, Video> database = new HashMap<>();


    public MultiLevelCache(int capacity) {

        L1 = new LinkedHashMap<>(capacity, 0.75f, true) {

            protected boolean removeEldestEntry(Map.Entry<String, Video> eldest) {
                return size() > capacity;
            }
        };
    }

    /**
     * Retrieve video from cache hierarchy.
     */
    public Video getVideo(String id) {

        if (L1.containsKey(id)) {

            System.out.println("L1 Cache HIT");
            return L1.get(id);
        }

        if (L2.containsKey(id)) {

            System.out.println("L2 Cache HIT");

            Video v = L2.get(id);

            L1.put(id, v);

            return v;
        }

        System.out.println("L3 Database HIT");

        Video v = database.get(id);

        if (v != null)
            L2.put(id, v);

        return v;
    }

    public void addVideo(Video v) {
        database.put(v.id, v);
    }

    public static void main(String[] args) {

        MultiLevelCache cache = new MultiLevelCache(3);

        cache.addVideo(new Video("video_123", "MovieData"));
        cache.addVideo(new Video("video_999", "SeriesData"));

        cache.getVideo("video_123");
        cache.getVideo("video_123");
        cache.getVideo("video_999");
    }
}