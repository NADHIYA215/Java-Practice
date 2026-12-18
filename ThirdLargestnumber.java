package arr;

public class ThirdLargestnumber {

	public static void main(String[] args) {
		int arr[]= {80,10,40,50,30};
		int third=0;
		int second=0;
		int max=0;
		
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				
				third=second;
				second=max;
				max=arr[i];
				
				
			}
			else if(arr[i]>third) {
				third=arr[i];
			}
		}
		System.out.println("max:"+third);
	}

}
