package arr;
import java.util.*;

public class DuplicateRemoveInArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[]=new int[7];
		System.out.println("Enter the number:");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++) {
			boolean duplicate=false;
			
			for(int j=0;j<i;j++) {
				if(a[i]==a[j]) {
					duplicate =true;
					break;
				}
			}
			if(duplicate==false) {
				System.out.print(a[i]+" ");
			}
		}

	}

}
