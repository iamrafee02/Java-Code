package questionpractice;

import java.util.Scanner;

public class CheckPalindrome {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = scanner.nextInt();
		
		if(isPalindrome(n)) {
			System.out.println(n + " is s palindrome number");
		}else {
			System.out.println(n + " is not a palindrome number");
		}
		scanner.close();
	}
	
	public static boolean isPalindrome(int n) {
		
		int original = n;
		int reversed = 0;
		
		while(n > 0) {
			int digit = n % 10;
			reversed = reversed * 10 + digit;
			n = n / 10;
		}
		return reversed == original;
	}
}
