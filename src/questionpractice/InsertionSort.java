package questionpractice;

public class InsertionSort {
	public static void main(String[] args) {
		
		int[] a = {18, 12, 20, 5, 15, 30, 10};
		
		insertionSort(a);
		
		for(int element : a) {
			System.out.print(element + " ");
		}
		
	}
	public static void insertionSort(int[] a) {
		int n = a.length;
		
		for(int i = 1; i < n; i++) {
			int key = a[i];
			
			int j = i - 1;
			while(j >= 0 && a[j] > key) {
				a[j + 1] = a[j];
				j--;
			}
			a[j + 1] = key;
		}
	}
}
