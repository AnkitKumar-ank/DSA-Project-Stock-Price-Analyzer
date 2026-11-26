import java.io.*;
import java.util.*;

public class StockPriceAnalyzer {

    private static final String FILE_NAME = "prices.txt";
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Double> prices = new ArrayList<>();

    public static void main(String[] args) {

        loadPricesFromFile();

        System.out.println("====================================");
        System.out.println("       STOCK PRICE ANALYZER");
        System.out.println("====================================");

        int choice;

        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addPrice();
                    break;

                case 2:
                    displayPrices();
                    break;

                case 3:
                    analyzePrices();
                    break;

                case 4:
                    sortPricesAscending();
                    break;

                case 5:
                    binarySearchPrice();
                    break;

                case 6:
                    savePricesToFile();
                    System.out.println("Prices saved successfully!");
                    System.out.println("Thank you for using Stock Price Analyzer.");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1 to 6.");
            }

        } while (choice != 6);

        sc.close();
    }

    // Display menu
    public static void showMenu() {

        System.out.println("\n------------- MENU -------------");
        System.out.println("1. Add a stock price");
        System.out.println("2. Display all stock prices");
        System.out.println("3. Analyze prices");
        System.out.println("4. Sort prices in ascending order");
        System.out.println("5. Search a price using Binary Search");
        System.out.println("6. Exit and save");
        System.out.println("-------------------------------");
    }

    // Add a new stock price
    public static void addPrice() {

        double price = readPositiveDouble("Enter stock price: ");

        prices.add(price);

        System.out.printf("Price added. Day %d: %.2f%n",
                prices.size(), price);
    }

    // Display all prices
    public static void displayPrices() {

        if (prices.isEmpty()) {
            System.out.println("No prices available.");
            return;
        }

        System.out.println("\nStock Prices:");

        for (int i = 0; i < prices.size(); i++) {
            System.out.printf("Day %d: %.2f%n",
                    i + 1, prices.get(i));
        }
    }

    // Analyze highest, lowest and average price
    public static void analyzePrices() {

        if (prices.isEmpty()) {
            System.out.println("No prices available for analysis.");
            return;
        }

        double highest = prices.get(0);
        double lowest = prices.get(0);
        double sum = 0;

        int highestDay = 1;
        int lowestDay = 1;

        for (int i = 0; i < prices.size(); i++) {

            double current = prices.get(i);
            sum += current;

            if (current > highest) {
                highest = current;
                highestDay = i + 1;
            }

            if (current < lowest) {
                lowest = current;
                lowestDay = i + 1;
            }
        }

        double average = sum / prices.size();

        System.out.println("\n--------- ANALYSIS ---------");

        System.out.printf("Highest: %.2f (Day %d)%n",
                highest, highestDay);

        System.out.printf("Lowest : %.2f (Day %d)%n",
                lowest, lowestDay);

        System.out.printf("Average: %.2f%n", average);

        System.out.println("--------------------------");
    }

    // Sort prices using Bubble Sort
    public static void sortPricesAscending() {

        if (prices.isEmpty()) {
            System.out.println("No prices available to sort.");
            return;
        }

        ArrayList<Double> sortedList = new ArrayList<>(prices);

        bubbleSort(sortedList);

        System.out.println("\nPrices sorted in ascending order:");

        for (int i = 0; i < sortedList.size(); i++) {
            System.out.printf("%d. %.2f%n",
                    i + 1, sortedList.get(i));
        }
    }

    // Bubble Sort implementation
    public static void bubbleSort(ArrayList<Double> list) {

        int n = list.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (list.get(j) > list.get(j + 1)) {

                    double temp = list.get(j);

                    list.set(j, list.get(j + 1));

                    list.set(j + 1, temp);
                }
            }
        }
    }

    // Search stock price using Binary Search
    public static void binarySearchPrice() {

        if (prices.isEmpty()) {
            System.out.println("No prices available to search.");
            return;
        }

        double target = readPositiveDouble(
                "Enter price to search for: ");

        ArrayList<Double> sortedList = new ArrayList<>(prices);

        bubbleSort(sortedList);

        int result = binarySearch(sortedList, target);

        if (result != -1) {

            System.out.printf(
                    "Price %.2f found at position %d in the sorted list.%n",
                    target, result + 1);

        } else {

            System.out.printf(
                    "Price %.2f not found in the list.%n",
                    target);
        }
    }

    // Binary Search implementation
    public static int binarySearch(ArrayList<Double> list,
                                  double target) {

        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            double value = list.get(mid);

            if (Math.abs(value - target) < 0.000001) {
                return mid;
            }

            else if (value < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return -1;
    }

    // Load stock prices from file
    public static void loadPricesFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No existing data found. Starting fresh.");
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                try {

                    double value = Double.parseDouble(line);

                    if (value > 0 && Double.isFinite(value)) {
                        prices.add(value);
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid data: " + line);
                }
            }

            System.out.println("Loaded " + prices.size()
                    + " prices from file.");

        } catch (IOException e) {

            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // Save stock prices to file
    public static void savePricesToFile() {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(FILE_NAME))) {

            for (double price : prices) {
                writer.printf(Locale.US, "%.2f%n", price);
            }

            System.out.println("Data saved to prices.txt successfully.");

        } catch (IOException e) {

            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Read integer input safely
    public static int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = sc.nextLine().trim();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a whole number.");
            }
        }
    }

    // Read positive stock price safely
    public static double readPositiveDouble(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = sc.nextLine().trim();

            try {

                double value = Double.parseDouble(input);

                if (value > 0 && Double.isFinite(value)) {
                    return value;
                }

                System.out.println(
                        "Invalid price. Enter a positive number.");

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid price. Enter a positive number.");
            }
        }
    }
}
