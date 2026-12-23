package string;
import java.util.*;

public class Replace_word {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		String oldWord=sc.nextLine();
		String newWord=sc.nextLine();
		String result=s.replace(oldWord,newWord);
		System.out.println("updated string:"+result);

	}

}
