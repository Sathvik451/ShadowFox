import java.util.InputMismatchException;
import java.util.Scanner;
public class Calculator {
    public static double add(double a, double b) { return a + b; }
    public static double subtract(double a, double b) { return a - b; }
    public static double multiply(double a, double b) { return a * b; }
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("You can't divide by zero.");
            return Double.NaN;
        }
        return a / b;
    }
    public static double squareRoot(double a) {
        if (a < 0) {
            System.out.println("It can't take the square root of a negative number!");
            return Double.NaN;
        }
        return Math.sqrt(a);
    }
    public static double power(double base, double exponent) { return Math.pow(base, exponent); }
    public static double celsiusToFahrenheit(double c) { return (c * 9 / 5) + 32; }
    public static double fahrenheitToCelsius(double f) { return (f - 32) * 5 / 9; }
    public static double usdToInr(double usd) { return usd * 83.0; } 
    public static double inrToUsd(double inr) { return inr / 83.0; }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        System.out.println("Welcome to the Calculator.");
             do {
            System.out.println("\n--- Calculator ---");
            System.out.println("1.  Add two numbers");
            System.out.println("2.  Subtract two numbers");
            System.out.println("3.  Multiply two numbers");
            System.out.println("4.  Divide two numbers");
            System.out.println("5.  Square Root");
            System.out.println("6.  Power");
            System.out.println("7.  Celsius ->  Fahrenheit");
            System.out.println("8.  Fahrenheit  ->  Celsius");
            System.out.println("9.  USD ->  INR");
            System.out.println("10. INR ->  USD");
            System.out.println("0.  Exit");
            System.out.print("Enter your choice ");

            try {
                choice = sc.nextInt();
                double num1, num2, result;

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter two numbers separated by space: ");
                        num1 = sc.nextDouble();
                        num2 = sc.nextDouble();
                        System.out.println("Result: " + add(num1, num2));
                    }
                    case 2 -> {
                        System.out.print("Enter two numbers separated by space: ");
                        num1 = sc.nextDouble();
                        num2 = sc.nextDouble();
                        System.out.println("Result: " + subtract(num1, num2));
                    }
                    case 3 -> {
                        System.out.print("Enter two numbers separated by space: ");
                        num1 = sc.nextDouble();
                        num2 = sc.nextDouble();
                        System.out.println("Result: " + multiply(num1, num2));
                    }
                    case 4 -> {
                        System.out.print("Enter two numbers separated by space: ");
                        num1 = sc.nextDouble();
                        num2 = sc.nextDouble();
                        result = divide(num1, num2);
                        if (!Double.isNaN(result)) System.out.println("Result: " + result);
                    }
                    case 5 -> {
                        System.out.print("Enter a number: ");
                        num1 = sc.nextDouble();
                        result = squareRoot(num1);
                        if (!Double.isNaN(result)) System.out.println("Result: " + result);
                    }
                    case 6 -> {
                        System.out.print("Enter base and exponent separated by space: ");
                        num1 = sc.nextDouble();
                        num2 = sc.nextDouble();
                        System.out.println("Result: " + power(num1, num2));
                    }
                    case 7 -> {
                        System.out.print("Enter temperature in Celsius: ");
                        num1 = sc.nextDouble();
                        System.out.println("Fahrenheit: " + celsiusToFahrenheit(num1));
                    }
                    case 8 -> {
                        System.out.print("Enter temperature in Fahrenheit: ");
                        num1 = sc.nextDouble();
                        System.out.println("Celsius: " + fahrenheitToCelsius(num1));
                    }
                    case 9 -> {
                        System.out.print("Enter amount in USD: ");
                        num1 = sc.nextDouble();
                        System.out.println("INR: " + usdToInr(num1));
                    }
                    case 10 -> {
                        System.out.print("Enter amount in INR: ");
                        num1 = sc.nextDouble();
                        System.out.println("USD: " + inrToUsd(num1));
                    }
                    case 0 -> System.out.println("Thank You");
                    default -> System.out.println("Invalid choice, please try again!");
                }
            } catch (InputMismatchException e) {
                System.out.println("That doesn't look like a number. Please try again!");
                sc.nextLine(); 
            }
        } while (choice != 0);
        sc.close();
    }
}
