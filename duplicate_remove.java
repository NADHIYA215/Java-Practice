package string;
import java.util.*;
import java.util.regex.*;

public class duplicate_remove {

	public static void main(String[] args) {
		String s="Programming";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(result.indexOf(ch)==-1) {
				result=result+ch;
			}
		}
		System.out.println(result);

	}

}
