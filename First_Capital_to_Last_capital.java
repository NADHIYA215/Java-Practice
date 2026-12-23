package string;
import java.util.*;

public class First_Capital_to_Last_capital {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		
		char first=Character.toUpperCase(s.charAt(0));
		char last=Character.toUpperCase(s.charAt(s.length()-1));
		String result=first+s.substring(1, s.length()-1)+last;
		System.out.println(result);
		
		

	}

}
