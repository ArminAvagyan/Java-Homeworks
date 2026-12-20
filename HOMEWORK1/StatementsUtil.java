public class StatementsUtil {

    /**
     * Checks whether the given integer is even or odd.
     *
     * @param x the integer to check
     * @return true if x is even, false otherwise
     */
    public static boolean isEven(int x) {
        return x % 2 == 0;
    }

    /**
     * Checks whether the given integer is positive or negative.
     *
     * @param x the integer to check
     * @return true if x is positive, false otherwise
     */
    public static boolean isPositive(int x) {
        return x > 0;
    }

    /**
     * Checks whether x is between 5 and 8 or between 15 and 20.
     *
     * @param x the integer to check
     * @return true if the condition is satisfied, false otherwise
     */
    public static boolean isInRanges(int x) {
        return (x > 5 && x < 8) || (x > 15 && x < 20);
    }

    /**
     * Checks whether the given integer is divisible by both 5 and 7.
     *
     * @param x the integer to check
     * @return true if divisible by both 5 and 7, false otherwise
     */
    public static boolean isDivisibleBy5And7(int x) {
        return x % 5 == 0 && x % 7 == 0;
    }

    /**
     * Checks whether the second digit of a three-digit integer is 7.
     *
     * @param x the three-digit integer to check
     * @return true if the second digit is 7, false otherwise
     */
    public static boolean hasSecondDigit7(int x) {
        return (x / 10) % 10 == 7;
    }

    /**
     * Checks whether point (x, y) is inside the circle
     * centered at (0, 5) with radius 5.
     *
     * @param x the x-coordinate of the point
     * @param y the y-coordinate of the point
     * @return true if the point is inside the circle, false otherwise
     */
    public static boolean isInsideCircle(double x, double y) {
        return x * x + (y - 5) * (y - 5) < 25;
    }

    /**
     * Finds the largest of three integers.
     *
     * @param a the first integer
     * @param b the second integer
     * @param c the third integer
     * @return the largest of the three integers
     */
    public static int maxOfThree(int a, int b, int c) {
        int max = a;

        if (b > max) {
            max = b;
        }

        if (c > max) {
            max = c;
        }

        return max;
    }

    /**
     * Checks whether the given year is a leap year.
     *
     * @param year the year to check
     * @return true if the year is a leap year, false otherwise
     */
    public static boolean isLeapYear(int year) {
        return year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0);
    }

    /**
     * Prints numbers from 1 to 200 to the console.
     */
    public static void printNumbers() {
        for (int i = 1; i <= 200; i++) {
            System.out.println(i);
        }
    }

    /**
     * Prints the first digit of the given integer.
     *
     * @param x the integer whose first digit will be printed
     */
    public static void printFirstDigit(int x) {
        while (x >= 10) {
            x /= 10;
        }

        System.out.println(x);
    }

    /**
     * Prints x + y while x < 5 and y < 10.
     */
    public static void printSum() {
        int x = 1, y = 0;

        while (x < 5 && y < 10) {
            System.out.println(x + y);
            x++;
            y++;
        }
    }

    /**
     * Prints a square using *.
     */
    public static void printSquare() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /**
     * Calculates the sum of numbers divisible by 5 from 1 to N.
     * @param n the upper limit
     * @return the sum
     */
    public static int sumDivisibleBy5(int n) {
        int sum = 0;

        for (int i = 5; i <= n; i += 5) {
            sum += i;
        }

        return sum;
    }

    /**
     * Calculates the product of two-digit even numbers from 1 to N.
     * @param n the upper limit
     * @return the product
     */
    public static long productEvenNumbers(int n) {
        long product = 1;

        for (int i = 10; i <= n; i += 2) {
            product *= i;
        }

        return product;
    }

    /**
     * Calculates the arithmetic mean of the smallest and largest numbers from 1 to N.
     * @param n the upper limit
     * @return the arithmetic mean
     */
    public static double meanMinMax(int n) {
        return (1 + n) / 2.0;
    }

    /**
     * Calculates the sum of digits of a five-digit integer.
     * @param n the five-digit integer
     * @return the sum of its digits
     */
    public static int sumDigits(int n) {
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }

        return sum;
    }


    public static void main(String[] args) {
        System.out.println(isEven(8));
        System.out.println(isPositive(-3));
        System.out.println(isInRanges(7));
        System.out.println(isDivisibleBy5And7(35));
        System.out.println(hasSecondDigit7(273));
        System.out.println(isInsideCircle(0, 5));
        System.out.println(maxOfThree(4, 9, 6));
        System.out.println(isLeapYear(2024));
        printNumbers();
        printFirstDigit(5824);
        printSum();
        printSquare();
        System.out.println(sumDivisibleBy5(15));
        System.out.println(productEvenNumbers(14));
    }
}
