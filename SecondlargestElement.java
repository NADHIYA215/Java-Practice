package arr;

public class SecondlargestElement {

	public static void main(String[] args) {
		int arr[]= {10,50,30,70,90};
		int max=0;
		int smax=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				smax=max;
				max=arr[i];
				
			}
			else if(arr[i]>smax) {
				smax=arr[i];
			}
		}
		System.out.println("second maximum number"+smax);
		
		
	}

}
