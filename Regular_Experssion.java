package string;
import java.util.regex.*;

public class Regular_Experssion {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[0-9] +");//search
		Matcher m=p.matcher(s);
		if(m.find()) {
			System.out.println("Number found:"+m.group());
		}
		
		

	}

}
