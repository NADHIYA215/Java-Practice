package string;
import java.util.regex.*;

public class Number_pattern {

	public static void main(String[] args) {
		String s="Java";
		if(s.matches("[a-zA-Z]+")) {
			System.out.println("Only Alphabets");
		}
		else {
			System.out.println("Contains others");
		}

	}

}
