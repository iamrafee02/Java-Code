package questionpractice;

import java.util.Scanner;

public class SumOfNaturalNum {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = scanner.nextInt();

		int result = sumOfNaturalNum(n);
		System.out.print("Sum of n natural num is: " + result);
		scanner.close();
	}

	public static int sumOfNaturalNum(int n) {
		int sum = 0;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				sum++;
			}
		}
		return sum;
	}
}
