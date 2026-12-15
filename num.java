package haii;
import java.util.*;

public class num {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		if(a>0) {
			System.out.println("postive number");
			
		}
		else if(a<0){
			System.out.println("negative number");
		}
		else {
			System.out.println("Zero");
		}
		sc.close();

	}

}
