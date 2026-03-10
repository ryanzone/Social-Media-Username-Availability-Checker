import java.util.*;

/**
 * AutocompleteSystem suggests top search queries based on prefix.
 * Uses HashMap for frequency and Trie for prefix search.
 */
public class AutocompleteSystem {

    /**
     * Trie node for prefix matching.
     */
    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        List<String> queries = new ArrayList<>();
    }

    private TrieNode root = new TrieNode();

    /** query -> frequency */
    private Map<String, Integer> frequency = new HashMap<>();


    /**
     * Insert query into trie.
     */
    public void insertQuery(String query) {

        frequency.put(query, frequency.getOrDefault(query, 0) + 1);

        TrieNode node = root;

        for (char c : query.toCharArray()) {

            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);

            if (!node.queries.contains(query))
                node.queries.add(query);
        }
    }

    /**
     * Search autocomplete suggestions.
     */
    public List<String> search(String prefix) {

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {

            if (!node.children.containsKey(c))
                return new ArrayList<>();

            node = node.children.get(c);
        }

        PriorityQueue<String> heap =
                new PriorityQueue<>((a, b) -> frequency.get(a) - frequency.get(b));

        for (String q : node.queries) {

            heap.offer(q);

            if (heap.size() > 10)
                heap.poll();
        }

        List<String> result = new ArrayList<>();

        while (!heap.isEmpty())
            result.add(heap.poll());

        Collections.reverse(result);

        return result;
    }

    public static void main(String[] args) {

        AutocompleteSystem system = new AutocompleteSystem();

        system.insertQuery("java tutorial");
        system.insertQuery("javascript");
        system.insertQuery("java download");
        system.insertQuery("java tutorial");

        System.out.println(system.search("jav"));
    }
}