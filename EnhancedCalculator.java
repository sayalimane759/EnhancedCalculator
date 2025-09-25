import java.util.Scanner;

public class EnhancedCalculator {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Enhanced Calculator =====");
            System.out.println("1. Basic Arithmetic (+, -, *, /)");
            System.out.println("2. Scientific Functions (sqrt, power, factorial)");
            System.out.println("3. Unit Conversion (Temp, Currency)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> basicArithmetic();
                case 2 -> scientificFunctions();
                case 3 -> unitConversion();
                case 4 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
    }

    // 1. Basic Arithmetic
    public static void basicArithmetic() {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        switch (op) {
            case '+' -> System.out.println("Result = " + (a + b));
            case '-' -> System.out.println("Result = " + (a - b));
            case '*' -> System.out.println("Result = " + (a * b));
            case '/' -> {
                if (b != 0) System.out.println("Result = " + (a / b));
                else System.out.println("Error: Division by zero");
            }
            default -> System.out.println("Invalid operator!");
        }
    }

    // 2. Scientific Functions
    public static void scientificFunctions() {
        System.out.println("1. Square Root");
        System.out.println("2. Power");
        System.out.println("3. Factorial");
        System.out.print("Choose function: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> {
                System.out.print("Enter number: ");
                double num = sc.nextDouble();
                System.out.println("√" + num + " = " + Math.sqrt(num));
            }
            case 2 -> {
                System.out.print("Enter base: ");
                double base = sc.nextDouble();
                System.out.print("Enter exponent: ");
                double exp = sc.nextDouble();
                System.out.println(base + "^" + exp + " = " + Math.pow(base, exp));
            }
            case 3 -> {
                System.out.print("Enter number: ");
                int n = sc.nextInt();
                long fact = 1;
                for (int i = 1; i <= n; i++) fact *= i;
                System.out.println(n + "! = " + fact);
            }
            default -> System.out.println("Invalid choice.");
        }
    }

    // 3. Unit Conversion
    public static void unitConversion() {
        System.out.println("1. Celsius → Fahrenheit");
        System.out.println("2. Fahrenheit → Celsius");
        System.out.println("3. INR → USD");
        System.out.println("4. USD → INR");
        System.out.print("Choose conversion: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> {
                System.out.print("Enter °C: ");
                double c = sc.nextDouble();
                System.out.println(c + "°C = " + ((c * 9 / 5) + 32) + "°F");
            }
            case 2 -> {
                System.out.print("Enter °F: ");
                double f = sc.nextDouble();
                System.out.println(f + "°F = " + ((f - 32) * 5 / 9) + "°C");
            }
            case 3 -> {
                System.out.print("Enter INR: ");
                double inr = sc.nextDouble();
                System.out.println(inr + " INR = " + (inr * 0.012) + " USD");
            }
            case 4 -> {
                System.out.print("Enter USD: ");
                double usd = sc.nextDouble();
                System.out.println(usd + " USD = " + (usd * 83) + " INR");
            }
            default -> System.out.println("Invalid choice.");
        }
    }
}
