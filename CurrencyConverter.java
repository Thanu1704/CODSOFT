import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    private static final Map<String, Double> rates = new HashMap<>();

    static {
        // base currency: USD (just an example)
        rates.put("USD", 1.0);
        rates.put("INR", 83.0);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.78);
        rates.put("JPY", 141.0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CURRENCY CONVERTER ===");
        System.out.println("Available currencies: " + rates.keySet());

        System.out.print("Enter base currency (e.g., USD): ");
        String from = scanner.next().toUpperCase();

        System.out.print("Enter target currency (e.g., INR): ");
        String to = scanner.next().toUpperCase();

        if (!rates.containsKey(from) || !rates.containsKey(to)) {
            System.out.println("One of the currencies is not supported.");
            scanner.close();
            return;
        }

        System.out.print("Enter amount to convert: ");
        double amount;
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a valid numeric amount: ");
            scanner.next();
        }
        amount = scanner.nextDouble();

        double converted = convert(from, to, amount);

        System.out.printf("Converted Amount: %.2f %s", converted, to);
        scanner.close();
    }

    private static double convert(String from, String to, double amount) {
        double amountInUsd = amount / rates.get(from);
        return amountInUsd * rates.get(to);
    }
}