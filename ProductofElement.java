package arr;
import java.util.*;

public class ProductofElement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter the number:");
		int pro=1;
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
			pro=pro*a[i];
			
		}
		System.out.println("Product of all element :"+pro);
		
		

	}

}
