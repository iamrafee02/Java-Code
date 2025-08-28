package questionpractice;

import java.util.Scanner;

public class CheckStrongNumber {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = scanner.nextInt();

		if (isStrong(n)) {
			System.out.println(n + " is a strong number!!!");
		} else {
			System.out.println(n + " is not a strong number!!!");
		}
		scanner.close();
	}

	public static boolean isStrong(int n) {
		int original = n;
		int sum = 0;

		while (n > 0) {
			int digit = n % 10;
			sum = sum + factorial(digit);
			n = n / 10;
		}
		return sum == original;
	}

	public static int factorial(int n) {
		int fact = 1;
		for (int i = 2; i <= n; i++) {
			fact = fact * i;
		}
		return fact;
	}
}
