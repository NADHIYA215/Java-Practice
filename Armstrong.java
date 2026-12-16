package haii;

public class Armstrong {

	public static void main(String[] args) {
		int n=407;
		int temp=n;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			sum=sum+(digit*digit*digit);
			n=n/10;
			
		}
		if(temp==sum) {
			System.out.println("Armstrong number");
		}
		else {
			System.out.println("Not Armstronge number");
		}

	}

}
