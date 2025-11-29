package strukturdata;

public class CountingSort {
	public static void countingSort(int[] arr) {
		int max = arr[0];
		
		for (int num : arr) {
			if (num > max) max = num;
		}
		
		int[] counter = new int[max + 1];
		
		for (int num : arr) {
			counter[num]++;
		}
		
		int index = 0;
		for (int i = counter.length - 1; i >= 0; i--) {
			while (counter[i] > 0) {
				arr[index++] = i;
				counter[i]--;
			}
		}
	}
}
