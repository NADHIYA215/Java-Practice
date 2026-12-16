package hii;
import java.util.*;

public class maxif {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();
		if(a>b && a>c && a>d) {
			System.out.println("Maximum number is a :"+a);
		}
		else if(b>a && b>c && b>d){
			System.out.println("Maximum number is b:"+b);
		}
		else if(c>a && c>b && c>d) {
			System.out.println("Maximum number is c:"+c);
		}
		else {
			System.out.println("Maximum number is d:"+d);
		}


	}

}
