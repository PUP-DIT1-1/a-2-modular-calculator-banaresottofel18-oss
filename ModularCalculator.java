import java.util.*;

public class ModularCalculator {

    static double add(double a, double b) {
        return a + b;
    }
    
    static double subtract(double a, double b) {
        return a - b;
    }

    static double multiply(double a, double b) {
        return a * b;
    }

    static double divide(double a, double b) {
        if (b == 0) {
            return Double.NaN;
        }
        return a / b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Modular Calculator");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {

                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();

                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();

                double result;

                switch (choice) {

                    case 1:
                        result = add(num1, num2);
                        break;

                    case 2:
                        result = subtract(num1, num2);
                        break;

                    case 3:
                        result = multiply(num1, num2);
                        break;

                    case 4:
                        result = divide(num1, num2);
                        if (Double.isNaN(result)) {
                            System.out.println("Cannot divide by zero!");
                            continue;
                        }
                        break;

                    default:
                        result = 0;
                }

                System.out.println("Result: " + result);
            }
            else if (choice != 5) {
                System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        System.out.println("Program Ended.");
        sc.close();
    }
}
