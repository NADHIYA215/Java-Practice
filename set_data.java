package oops;
class Student{
	private int rollNumber;
	private String name;
	public void set_Data(int r,String n) {
		rollNumber=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll Number:"+rollNumber);
		System.out.println("Name:"+name);
	}
	
}

public class set_data {

	public static void main(String[] args) {
		Student s=new Student();
		s.set_Data(101,"Anu");
		s.display();

	}

}
