// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.Scanner;

public final class Calculator {
    private Calculator() {
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("First number: ");
            final double left = input.nextDouble();
            System.out.print("Operator (+, -, *, /): ");
            final String operatorInput = input.next();
            if (operatorInput.length() != 1) {
                throw new IllegalArgumentException("Enter one operator character.");
            }
            System.out.print("Second number: ");
            final double right = input.nextDouble();

            System.out.println("Result: "
                    + calculate(left, operatorInput.charAt(0), right));
        } catch (ArithmeticException | IllegalArgumentException exception) {
            System.err.println("Error: " + exception.getMessage());
        }
    }

    public static double calculate(double left, char operator, double right) {
        return switch (operator) {
            case '+' -> left + right;
            case '-' -> left - right;
            case '*' -> left * right;
            case '/' -> {
                if (right == 0.0) {
                    throw new ArithmeticException("division by zero");
                }
                yield left / right;
            }
            default -> throw new IllegalArgumentException("operator: " + operator);
        };
    }
}