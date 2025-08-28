package questionpractice;

import java.util.Scanner;

public class ArmStrongNumber {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = scanner.nextInt();
		
		if(isAmrStrong(n)) {
			System.out.println(n + " is s armstrong number");
		}else {
			System.out.println(n + " is not a armstrong number");
		}
		scanner.close();
	}
	public static boolean isAmrStrong(int n) {
		int temp = n, digits = String.valueOf(n).length();
		double sum = 0;
		
		while(n > 0) {
			int digit = n % 10;
			sum = sum + Math.pow(digit, digits);
			n = n / 10;
		}
		return sum == temp;
	}
}
