package questionpractice;

import java.util.Scanner;

public class SumOfNNaturalNum {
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
			sum = sum + i;
		}
		return sum;
	}
}
