package questionpractice;

import java.util.Scanner;

public class PrintFibonacci {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = scanner.nextInt();
		
		System.out.println("Fibonacci series is:");
		pritFibonacci(n);
		scanner.close();
	}
	public static void pritFibonacci(int terms) {
		int a = 0;
		int b = 1;
		
		for(int i = 0; i < terms; i++) {
			System.out.print(a + " ");
			int temp = a + b;
			a = b;
			b = temp;
		}
	}
}
