import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Show currency menu
        System.out.println("Select Base Currency:");
        System.out.println("1. USD");
        System.out.println("2. INR");
        System.out.println("3. EUR");
        System.out.print("Enter choice: ");
        int baseChoice = sc.nextInt();

        System.out.println("Select Target Currency:");
        System.out.println("1. USD");
        System.out.println("2. INR");
        System.out.println("3. EUR");
        System.out.print("Enter choice: ");
        int targetChoice = sc.nextInt();

        // Step 2: Take amount input
        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        // Step 3: Define manual exchange rates (for simplicity)
        // 1 USD = 83 INR, 1 EUR = 90 INR, 1 EUR = 1.08 USD
        double convertedAmount = 0.0;

        // Conversion logic
        if (baseChoice == 1 && targetChoice == 2) { // USD to INR
            convertedAmount = amount * 83;
        } else if (baseChoice == 2 && targetChoice == 1) { // INR to USD
            convertedAmount = amount / 83;
        } else if (baseChoice == 1 && targetChoice == 3) { // USD to EUR
            convertedAmount = amount / 1.08;
        } else if (baseChoice == 3 && targetChoice == 1) { // EUR to USD
            convertedAmount = amount * 1.08;
        } else if (baseChoice == 2 && targetChoice == 3) { // INR to EUR
            convertedAmount = amount / 90;
        } else if (baseChoice == 3 && targetChoice == 2) { // EUR to INR
            convertedAmount = amount * 90;
        } else if (baseChoice == targetChoice) { // Same currency
            convertedAmount = amount;
        } else {
            System.out.println("Invalid currency choice!");
            System.exit(0);
        }

        // Step 4: Display result
        String[] currencySymbols = {"USD", "INR", "EUR"};
        System.out.println(amount + " " + currencySymbols[baseChoice - 1] + " = " +
                           convertedAmount + " " + currencySymbols[targetChoice - 1]);
    }
}
