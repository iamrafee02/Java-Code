package questionpractice;

public class BubbleSort {
	public static void main(String[] args) {
		int[] a = {10, 18, 15, 19, 12, 11};
		
		bubbleSort(a);
		
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
	
	public static void bubbleSort(int[] a) {
		for(int i = 0; i < a.length - i; i++) {
			int x = 0;
			for(int j = 0; j < a.length - 1 - i; j++) {
				if(a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					x++;
				}
			}
			if(x == 0)
				break;
		}
	}
}
