import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class UsernameChecker {
    private final Map<String, Integer> usernames = new ConcurrentHashMap<>();
    private final Map<String, Integer> attempts = new ConcurrentHashMap<>();
    private int nextUserId = 1; // auto-increment userId for demo

    // Register a new user
    public void registerUser(String username) {
        usernames.put(username, nextUserId++);
    }

    // Check if a username is available
    public boolean checkAvailability(String username) {
        attempts.merge(username, 1, Integer::sum);
        return !usernames.containsKey(username);
    }

    // Suggest alternative usernames
    public List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();
        String[] variants = {
                username + "1",
                username + "2",
                username.replace("_", "."),
                username + "123"
        };
        for (String variant : variants) {
            if (!usernames.containsKey(variant)) {
                suggestions.add(variant);
            }
        }
        return suggestions;
    }

    // Get the most attempted username
    public String getMostAttempted() {
        return attempts.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public static void main(String[] args) {
        UsernameChecker checker = new UsernameChecker();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Username System ---");
            System.out.println("1. Register username");
            System.out.println("2. Check availability");
            System.out.println("3. Suggest alternatives");
            System.out.println("4. Show most attempted");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter username to register: ");
                    String regUser = scanner.nextLine();
                    if (checker.checkAvailability(regUser)) {
                        checker.registerUser(regUser);
                        System.out.println("Registered successfully!");
                    } else {
                        System.out.println("Username already taken.");
                    }
                    break;

                case 2:
                    System.out.print("Enter username to check: ");
                    String checkUser = scanner.nextLine();
                    boolean available = checker.checkAvailability(checkUser);
                    System.out.println("Availability: " + (available ? "Available" : "Taken"));
                    break;

                case 3:
                    System.out.print("Enter username for suggestions: ");
                    String sugUser = scanner.nextLine();
                    List<String> suggestions = checker.suggestAlternatives(sugUser);
                    System.out.println("Suggestions: " + suggestions);
                    break;

                case 4:
                    String mostAttempted = checker.getMostAttempted();
                    System.out.println("Most attempted username: " + mostAttempted);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}