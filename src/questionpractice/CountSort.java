package questionpractice;

public class CountSort {
	public static void main(String[] args) {

		int[] a = { 12, 10, 20, 18, 12, 16, 15 };

		countSount(a);

		for (int element : a) {
			System.out.print(element + " ");
		}
	}

	public static void countSount(int[] a) {
		int min = a[0], max = a[0];
		for (int x : a) {
			if (x > max)
				max = x;
			else if (x < min)
				min = x;
		}

		int[] freq = new int[max - min + 1];
		for (int x : a) {
			freq[x - min]++;
		}

		for (int i = 0, j = 0; i < freq.length; i++) {
			while (freq[i] > 0) {
				a[j++] = i + min;
				freq[i]--;
			}
		}
	}
}
