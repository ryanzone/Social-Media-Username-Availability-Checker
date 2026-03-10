import java.util.*;

/**
 * TransactionAnalyzer detects financial patterns using hash tables.
 */
public class TransactionAnalyzer {

    static class Transaction {

        int id;
        int amount;
        String merchant;
        long time;

        Transaction(int id, int amount, String merchant, long time) {
            this.id = id;
            this.amount = amount;
            this.merchant = merchant;
            this.time = time;
        }
    }

    private List<Transaction> transactions = new ArrayList<>();


    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    /**
     * Classic Two-Sum using HashMap.
     */
    public void findTwoSum(int target) {

        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                System.out.println(
                        "Match: " + map.get(complement).id + " + " + t.id);
            }

            map.put(t.amount, t);
        }
    }

    /**
     * Detect duplicate payments.
     */
    public void detectDuplicates() {

        Map<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "_" + t.merchant;

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(t);
        }

        for (String key : map.keySet()) {

            if (map.get(key).size() > 1)
                System.out.println("Duplicate detected: " + key);
        }
    }

    public static void main(String[] args) {

        TransactionAnalyzer analyzer = new TransactionAnalyzer();

        analyzer.addTransaction(new Transaction(1, 500, "StoreA", 1000));
        analyzer.addTransaction(new Transaction(2, 300, "StoreB", 1010));
        analyzer.addTransaction(new Transaction(3, 200, "StoreC", 1020));

        analyzer.findTwoSum(500);

        analyzer.detectDuplicates();
    }
}