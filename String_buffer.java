package string;

public class String_buffer {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Java");//modify the string in object
		sb.append("Programming");
		sb.insert(4,"Language");
		System.out.println(sb);
		

	}

}
