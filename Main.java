import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import content.*;
import members.*;

public class Main {
    private static List<Content> contentLibrary = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static Member currentUser;

    public static void main(String[] args) {
        initializeContent();

        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private static void initializeContent() {
        contentLibrary.add(new ShortDrama("Love in Paris"));
        contentLibrary.add(new ShortDrama("Office Romance"));
        contentLibrary.add(new TVSeries("Stranger Things"));
        contentLibrary.add(new TVSeries("Breaking Bad"));
        contentLibrary.add(new Documentary("Planet Earth"));
        contentLibrary.add(new Documentary("The Last Dance"));
        contentLibrary.add(new Movie("Inception", 15000));
        contentLibrary.add(new Movie("Interstellar", 15000));
        contentLibrary.add(new Movie("Avengers: Endgame", 20000));
    }

    private static void showLoginMenu() {
        System.out.println("\n=== Strawberry TV Login ===");
        System.out.println("1. Login as Regular User (Free)");
        System.out.println("2. Login as Basic User (Rp 50.000 Balance)");
        System.out.println("3. Login as Premium User (Rp 200.000 Balance)");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                currentUser = new RegularMember("Regular User");
                System.out.println("Logged in as Regular User.");
                break;
            case 2:
                currentUser = new BasicMember("Basic User", 50000);
                System.out.println("Logged in as Basic User.");
                break;
            case 3:
                currentUser = new PremiumMember("Premium User", 200000);
                System.out.println("Logged in as Premium User.");
                break;
            case 4:
                System.out.println("Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid option.");
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== Strawberry TV Menu (" + currentUser.getName() + ") ===");

        if (currentUser instanceof CoinOperated) {
            System.out.println("Coins: " + ((CoinOperated) currentUser).getCoins());
        }
        if (currentUser.getBalance() > 0 || currentUser instanceof BasicMember
                || currentUser instanceof PremiumMember) {
            // Show balance for everyone essentially, though Regular starts with 0
            System.out.println("Balance: Rp " + currentUser.getBalance());
        }

        System.out.println("1. View Content Library");
        System.out.println("2. Watch Something");

        if (currentUser instanceof CoinOperated) {
            System.out.println("3. Watch Ad (Earn 1 Coin)");
        }

        System.out.println("0. Logout");
        System.out.print("Choose an option: ");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                printContentLibrary();
                break;
            case 2:
                watchContentFlow();
                break;
            case 3:
                if (currentUser instanceof CoinOperated) {
                    ((CoinOperated) currentUser).earnCoins(1);
                    System.out.println("You watched an ad. Coins earned!");
                } else {
                    System.out.println("Invalid option.");
                }
                break;
            case 0:
                currentUser = null;
                System.out.println("Logged out.");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private static void printContentLibrary() {
        System.out.println("\n--- Content Library ---");
        for (int i = 0; i < contentLibrary.size(); i++) {
            Content c = contentLibrary.get(i);
            String info = (i + 1) + ". " + c.toString();
            if (c instanceof Movie) {
                info += " (Rent: Rp " + ((Movie) c).getRentPrice() + ")";
            }
            System.out.println(info);
        }
    }

    private static void watchContentFlow() {
        printContentLibrary();
        System.out.print("Enter the number of the content to watch (0 to cancel): ");
        int index = getIntInput();

        if (index > 0 && index <= contentLibrary.size()) {
            Content selectedContent = contentLibrary.get(index - 1);

            // Check for coin warning before watching logic for better UX
            if (currentUser instanceof CoinOperated && selectedContent instanceof ShortDrama) {
                CoinOperated coinUser = (CoinOperated) currentUser;
                if (coinUser.getCoins() < 1) {
                    System.out.println(">>> WARNING: You have 0 coins! You need coins to watch this.");
                    System.out.println(">>> Please go back to menu and 'Watch Ad' to earn coins.");
                    // We let them try anyway so the class logic handles the denial,
                    // or we could return here. Let's let them try so the standard message appears.
                }
            }

            currentUser.watch(selectedContent);
        } else if (index != 0) {
            System.out.println("Invalid selection.");
        }
    }

    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
