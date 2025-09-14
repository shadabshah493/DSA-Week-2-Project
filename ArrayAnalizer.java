package Lab2;

import java.util.Scanner;
public class ArrayAnalizer {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);


        System.out.print("How many numbers? ");
        int n = s.nextInt();
        int[] numbers = new int[n];
        int sum = 0, min = numbers[0], max = numbers[0];
        int evenCount = 0, oddCount = 0;


        for (int i = 0; i < n; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = s.nextInt();
            sum += numbers[i];

            if (i == 0) {
                min = numbers[i];
                max = numbers[i];
            } else {
                if (numbers[i] < min) min = numbers[i];
                if (numbers[i] > max) max = numbers[i];
            }

            if (numbers[i] % 2 == 0)
                evenCount++;
            else
                oddCount++;
        }

        double average = (double) sum / n;


        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);


        System.out.print("Reverse order: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

    }
}