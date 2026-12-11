
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;

public class Main {

    /**
     * 1. Calculates the reciprocal of an integer.
     * Throws an exception if the number is zero.
     */
    public static void reciprocal() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = scanner.nextInt();

            if (number == 0) {
                throw new ArithmeticException("Cannot divide by zero");
            }

            System.out.println("Reciprocal: " + (1.0 / number));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * 2. Calculates the sum of array elements.
     * Handles invalid input.
     */
    public static void arraySum() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter array size: ");
            int n = scanner.nextInt();

            if (n < 0) {
                throw new IllegalArgumentException("Invalid array size");
            }

            int[] array = new int[n];
            int sum = 0;

            System.out.println("Enter array elements:");

            for (int i = 0; i < n; i++) {
                array[i] = scanner.nextInt();
                sum += array[i];
            }

            System.out.println("Sum: " + sum);

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter integers only.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * 3. Divides two numbers.
     * Throws an exception if the second number is zero.
     */
    public static void division() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            double a = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double b = scanner.nextDouble();

            if (b == 0) {
                throw new ArithmeticException("Division by zero is not allowed");
            }

            System.out.println("Result: " + (a / b));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * 4. Reads and displays the contents of a file.
     */
    public static void readFile() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter file name: ");
            String fileName = scanner.nextLine();

            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }

            fileScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found or cannot be opened.");
        }
    }

    /**
     * 5. Calculates the square root of a number.
     * Uses try-catch-finally.
     */
    public static void squareRoot() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();

            if (number < 0) {
                throw new IllegalArgumentException("Invalid number");
            }

            System.out.println("Square root: " + Math.sqrt(number));

        } catch (Exception e) {
            System.out.println("Invalid number");

        } finally {
            System.out.println("Good bye");
        }
    }

    /**
     * 6. Demonstrates three custom exception types.
     */
    static class FirstException extends Exception {
    }

    static class SecondException extends Exception {
    }

    static class ThirdException extends Exception {
    }

    /**
     * Throws one of three custom exceptions.
     *
     * @param number determines which exception is thrown
     * @throws FirstException if number is 1
     * @throws SecondException if number is 2
     * @throws ThirdException if number is 3
     */
    public static void customExceptionMethod(int number)
            throws FirstException, SecondException, ThirdException {

        if (number == 1) {
            throw new FirstException();
        }

        if (number == 2) {
            throw new SecondException();
        }

        if (number == 3) {
            throw new ThirdException();
        }
    }

    /**
     * Calls the method and catches all three exceptions.
     */
    public static void customExceptions() {
        try {
            customExceptionMethod(2);

        } catch (Exception e) {
            System.out.println("An exception occurred: "
                    + e.getClass().getSimpleName());
        }
    }

    /**
     * 7. Validates the user's age.
     */
    public static void ageValidator() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();

            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Invalid age");
            }

            System.out.println("Your age is: " + age);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * 8. Validates an email address.
     */
    public static void emailValidator() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                throw new IllegalArgumentException("Invalid email address");
            }

            System.out.println("Valid email");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * 9. Divides two integers.
     * The second integer must be positive.
     */
    public static void positiveDivision() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter first integer: ");
            int a = scanner.nextInt();

            System.out.print("Enter second integer: ");
            int b = scanner.nextInt();

            if (b <= 0) {
                throw new ArithmeticException(
                        "Second number must be positive");
            }

            System.out.println("Quotient: " + (a / b));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * 10. Counts the number of words in a file.
     */
    public static void wordCounter() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter file name: ");
            String fileName = scanner.nextLine();

            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            int count = 0;

            while (fileScanner.hasNext()) {
                fileScanner.next();
                count++;
            }

            fileScanner.close();

            System.out.println("Word count: " + count);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found or cannot be opened.");
        }
    }

    /**
     * 11. Performs string operations:
     * uppercase, reverse and vowel counting.
     */
    public static void stringOperations() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a string: ");
            String str = scanner.nextLine();

            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException(
                        "Input string cannot be empty");
            }

            System.out.println("Uppercase: " + str.toUpperCase());

            String reversed = new StringBuilder(str).reverse().toString();
            System.out.println("Reversed: " + reversed);

            int count = 0;

            for (int i = 0; i < str.length(); i++) {
                char c = Character.toLowerCase(str.charAt(i));

                if (c == 'a' || c == 'e' || c == 'i' ||
                        c == 'o' || c == 'u') {
                    count++;
                }
            }

            System.out.println("Vowels count: " + count);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Main method for running the exercises.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        }
    }
}
