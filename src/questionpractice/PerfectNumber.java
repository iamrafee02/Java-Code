package questionpractice;

import java.util.Scanner;

public class PerfectNumber {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = scanner.nextInt();
		
		if(isPerfect(n)) {
			System.out.println(n + " is a perfect number");
		}else {
			System.out.println(n + " is not a perfect number");
		}
		scanner.close();
	}
	public static boolean isPerfect(int n) {
		int sum = 0;
		for(int i = 1; i < n; i++) { // excluding the number itself
			if(n % i == 0)
				sum = sum + i;
		}
		return sum == n;
	}
}
