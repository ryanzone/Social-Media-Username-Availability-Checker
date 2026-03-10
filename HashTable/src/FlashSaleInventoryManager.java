import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * FlashSaleInventoryManager simulates an e-commerce flash sale inventory system.
 *
 * Features:
 * - Real-time stock tracking
 * - O(1) product lookup using HashMap
 * - Thread-safe purchase operations
 * - FIFO waiting list when stock is exhausted
 */
public class FlashSaleInventoryManager {

    /** productId -> stock count */
    private ConcurrentHashMap<String, AtomicInteger> inventory = new ConcurrentHashMap<>();

    /** productId -> waiting list of users */
    private ConcurrentHashMap<String, LinkedHashMap<Integer, Integer>> waitingList = new ConcurrentHashMap<>();


    /**
     * Adds a product with stock.
     *
     * @param productId product identifier
     * @param stock number of units
     */
    public void addProduct(String productId, int stock) {
        inventory.put(productId, new AtomicInteger(stock));
        waitingList.put(productId, new LinkedHashMap<>());
    }


    /**
     * Checks stock availability.
     *
     * @param productId product identifier
     * @return available units
     */
    public int checkStock(String productId) {
        return inventory.get(productId).get();
    }


    /**
     * Handles purchase request.
     *
     * @param productId product identifier
     * @param userId customer id
     * @return purchase result message
     */
    public synchronized String purchaseItem(String productId, int userId) {

        AtomicInteger stock = inventory.get(productId);

        if (stock.get() > 0) {
            int remaining = stock.decrementAndGet();
            return "Success. Remaining stock: " + remaining;
        }

        LinkedHashMap<Integer, Integer> queue = waitingList.get(productId);

        queue.put(userId, queue.size() + 1);

        return "Out of stock. Added to waiting list. Position #" + queue.size();
    }


    /**
     * Program entry point.
     */
    public static void main(String[] args) {

        FlashSaleInventoryManager system = new FlashSaleInventoryManager();

        system.addProduct("IPHONE15_256GB", 100);

        System.out.println("Stock: " + system.checkStock("IPHONE15_256GB"));

        System.out.println(system.purchaseItem("IPHONE15_256GB", 12345));
        System.out.println(system.purchaseItem("IPHONE15_256GB", 67890));

        for (int i = 0; i < 100; i++) {
            system.purchaseItem("IPHONE15_256GB", i);
        }

        System.out.println(system.purchaseItem("IPHONE15_256GB", 99999));
    }
}