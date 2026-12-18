package arr;
import java.util.*;

public class CountEvenOddNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter the numbers:");
		int even=0;
		int odd=0;
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
			if(a[i]%2==0) {
				even++;		
			}
			else {
				odd++;	
			}
		}
		System.out.println("Even number:"+even);
		System.out.println("odd number:"+odd);
		

	}

}
