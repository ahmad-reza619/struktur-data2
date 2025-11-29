package strukturdata;

public class StrukturData2 {
	public static void main(String[] args) {
		int[] arr = {12,3,4,3,5,1,3,7,8,1,2,3};
		
		CountingSort.countingSort(arr);
		
		for (int num : arr) {
			System.out.println(num);
		}
	}
}
