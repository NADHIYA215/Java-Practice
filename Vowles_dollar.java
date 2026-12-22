package string;



public class Vowles_dollar {

	public static void main(String[] args) {
		/*Scanner sc=new Scanner(System.in);
		System.out.println("Enter word:");
		String word=sc.nextLine();
		String result="";
		for(int i=0;i<word.length();i++) {
			char ch =word.charAt(i);
			if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				result=result+"$";
			}
			else {
				result=result+ch;
			}
			
		}
		System.out.println(result);*/
		String s="Hello";
		String results=s.replaceAll("[aeiouAEIOU]","$");
		System.out.println(results);

	}

}


