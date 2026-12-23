package string;
import java.util.*;

public class remove_bracket_experssion {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Algebric Expressio:");
		String s=sc.nextLine();
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch =='('||ch==')') {
				continue;
			}
			result+=ch;
		}
		System.out.println(result);

	}

}
