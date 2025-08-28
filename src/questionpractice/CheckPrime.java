package questionpractice;

import java.util.Scanner;

public class CheckPrime {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = scanner.nextInt();

		if (isPrime(n)) {
			System.out.println(n + " is Prime");
		} else {
			System.out.println(n + " is not prime");
		}
		scanner.close();
	}

	public static boolean isPrime(int n) {
		if (n < 2) {
			return false;
		}
		if (n == 2 || n == 3) {
			return true;
		}
		if (n % 2 == 0 || n % 3 == 0) {
			return false;
		}

		for (int i = 5; i * i <= n; i += 6) {
			if (n % i == 0 || (n + 2) % i == 0) {
				return false;
			}
		}
		return true;
	}
}
