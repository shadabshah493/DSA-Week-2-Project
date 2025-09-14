package Lab2;

import java.util.*;
public class UtilityMethod {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static long multiply(int a, int b) {
        return (long) a * b;
    }

    public static double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero.");
            return Double.NaN;  // Not a Number
        }
        return (double) a / b;
    }

    public static int maxofThree(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two integers for addition: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Sum: " + add(a, b));

        System.out.print("Enter two integers for subtraction: ");
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.println("Difference: " + subtract(a, b));

        System.out.print("Enter two integers for multiplication: ");
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.println("Product: " + multiply(a, b));

        System.out.print("Enter two integers for division: ");
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.println("Quotient: " + divide(a, b));

        System.out.print("Enter three integers to find max: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        System.out.println("Maximum: " + maxofThree(x, y, z));

        System.out.print("Enter an integer to check if prime: ");
        int n = sc.nextInt();
        System.out.println(n + " is prime? " + isPrime(n));

        sc.close();
    }
}