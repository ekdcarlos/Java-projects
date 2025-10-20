import java.util.Scanner;

public class CurrencyConverter2 {
    // Exchange rates
    public static final double USD_TO_KSH = 129.42;
    public static final double EUR_TO_KSH = 150.98;
    public static final double USD_TO_EUR = 0.86;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== CURRENCY CONVERTER MENU ===");
            System.out.println("1. KSH to USD");
            System.out.println("2. KSH to EUR");
            System.out.println("3. USD to KSH");
            System.out.println("4. USD to EUR");
            System.out.println("5. EUR to KSH");
            System.out.println("6. EUR to USD");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");

            choice = scanner.nextInt();

            if (choice >= 1 && choice <= 6) {
                System.out.print("Enter amount to convert: ");
                double amount = scanner.nextDouble();
                double result = 0;

                switch (choice) {
                    case 1: // KSH to USD
                        result = amount / USD_TO_KSH;
                        System.out.printf("%.2f KSH = %.2f USD%n", amount, result);
                        break;

                    case 2: // KSH to EUR
                        result = amount / EUR_TO_KSH;
                        System.out.printf("%.2f KSH = %.2f EUR%n", amount, result);
                        break;

                    case 3: // USD to KSH
                        result = amount * USD_TO_KSH;
                        System.out.printf("%.2f USD = %.2f KSH%n", amount, result);
                        break;

                    case 4: // USD to EUR
                        result = amount * USD_TO_EUR;
                        System.out.printf("%.2f USD = %.2f EUR%n", amount, result);
                        break;

                    case 5: // EUR to KSH
                        result = amount * EUR_TO_KSH;
                        System.out.printf("%.2f EUR = %.2f KSH%n", amount, result);
                        break;

                    case 6: // EUR to USD
                        result = amount / USD_TO_EUR;
                        System.out.printf("%.2f EUR = %.2f USD%n", amount, result);
                        break;
                }
            } else if (choice != 7) {
                System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 7);

        System.out.println("Thank you for using Currency Converter!");
        scanner.close();
    }
}