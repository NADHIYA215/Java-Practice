package string;
import java.util.*;

public class Remove_duplicate_space {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		
		String result=s.trim().replaceAll("\\s+", " ");
		System.out.println("After remove of duplicate space:"+result);
		
			
			
		

	}

}
