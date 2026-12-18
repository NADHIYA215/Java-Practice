package arr;


public class AverageofArray {

	public static void main(String[] args) {
		int arr[]= {10,30,45,56};
		int sum=0;
		int avg=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
			avg=sum/arr.length;
		}
		System.out.println("Average :"+avg);

	}

}
