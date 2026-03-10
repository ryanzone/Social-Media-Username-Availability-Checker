import java.util.*;

/**
 * PlagiarismDetector compares documents using n-gram hashing.
 */
public class PlagiarismDetector {

    /** n-gram index */
    private HashMap<String, Set<String>> ngramIndex = new HashMap<>();

    private int n = 5;

    /**
     * Adds a document to the index.
     */
    public void addDocument(String docId, String text) {

        String[] words = text.split("\\s+");

        for (int i = 0; i <= words.length - n; i++) {

            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < n; j++)
                gram.append(words[i + j]).append(" ");

            String key = gram.toString().trim();

            ngramIndex.computeIfAbsent(key, k -> new HashSet<>()).add(docId);
        }
    }

    /**
     * Analyze document similarity.
     */
    public void analyzeDocument(String docId, String text) {

        String[] words = text.split("\\s+");

        HashMap<String, Integer> matchCount = new HashMap<>();

        int total = 0;

        for (int i = 0; i <= words.length - n; i++) {

            String gram = "";

            for (int j = 0; j < n; j++)
                gram += words[i + j] + " ";

            gram = gram.trim();

            total++;

            if (ngramIndex.containsKey(gram)) {

                for (String doc : ngramIndex.get(gram)) {
                    matchCount.put(doc, matchCount.getOrDefault(doc, 0) + 1);
                }
            }
        }

        for (String doc : matchCount.keySet()) {

            double similarity = (matchCount.get(doc) * 100.0) / total;

            System.out.println("Similarity with " + doc + ": " + similarity + "%");
        }
    }

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        detector.addDocument("essay_089", "machine learning is a branch of artificial intelligence");

        detector.addDocument("essay_092", "machine learning is a branch of artificial intelligence used in many systems");

        detector.analyzeDocument("essay_123",
                "machine learning is a branch of artificial intelligence");
    }
}