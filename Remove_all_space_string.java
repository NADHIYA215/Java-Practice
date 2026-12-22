package string;
import java.util.*;

public class Remove_all_space_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!Character.isWhitespace(ch)) {
				result+=ch;
				
				
				
			}
		}
		System.out.println("Remove all space in string:"+result);
		

	}

}
