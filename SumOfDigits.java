package SumOfDigit;

import java.util.Scanner;

public class SumOfDigits {
	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter a number: ");
        int num = scanner.nextInt();
        int sum = 0;

        while (num > 0) {
            int dig = num % 10;
            System.out.println("Digit = " + dig);
            sum = sum + dig;
            num = num / 10;
        }

        System.out.println("Sum of digits = " + sum);
        scanner.close();
	}
}
