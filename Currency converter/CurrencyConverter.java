import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in); //Initialise scanner for user input

        //Define exchange rates
        final double KES_TO_USD = 0.0078; //1 KES = 0.0078 USD
        final double KES_TO_EUR = 0.0072; // 1KES = 0.0072 EUR

        //User input
        System.out.println("Currency Converter: Kenya Shillings (KES) to USD or EUR");
        System.out.print("Enter amount in Kenya Shillings (KES): ");
        double kesAmount = scanner.nextDouble();

        //Choose currency
        System.out.println("Choose currency to convert to: ");
        System.out.println("1. US Dollar (USD)");
        System.out.println("2. Euro (EUR)");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = scanner.nextInt();

        //Validate input amount
        if (kesAmount < 0 ){
            System.out.println("Error: Please enter a positive amount!!");
        }
        else{
            //Convert based on user's choice
            if (choice == 1){
                double usdAmount = kesAmount * KES_TO_USD;
                System.out.printf("%.2f KES = %.2f USD%n", kesAmount, usdAmount);
                }
            else if(choice == 2){
                double eurAmount = kesAmount * KES_TO_EUR;
                System.out.printf("%.2f KES = %.2f EUR%n", kesAmount, eurAmount);
            }
            else {
                System.out.println("Error: Invalid choice. Please select 1 for USD or 2 for EUR. ");
            }
        }

        scanner.close();//Close scanner

    }
}