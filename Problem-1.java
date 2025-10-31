import java.util.Scanner;

public class Problem1 {

    static class Calculator {
        double a, b;
        String op;

        Calculator(double a, double b, String op) {
            this.a = a;
            this.b = b;
            this.op = op.toLowerCase();
        }

        double calculate() {
            switch (op) {
                case "add":
                case "addition":
                case "+":
                    return a + b;

                case "sub":
                case "subtract":
                case "subtraction":
                case "-":
                    return a - b;

                case "mul":
                case "multiply":
                case "multiplication":
                case "*":
                    return a * b;

                case "div":
                case "divide":
                case "division":
                case "/":
                    if (b == 0) throw new ArithmeticException("Division by zero not allowed");
                    return a / b;

                default:
                    throw new IllegalArgumentException("Invalid operator: " + op);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            double a = sc.nextDouble();

            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            sc.nextLine();

            System.out.print("Enter operation (add, sub, mul, div): ");
            String op = sc.nextLine().trim();

            Calculator calc = new Calculator(a, b, op);
            double ans = calc.calculate();

            System.out.println("Result: " + ans);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numeric values only.");
        } catch (ArithmeticException e) {
            System.out.println("Math error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
