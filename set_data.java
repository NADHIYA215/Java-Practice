package oops;
class student{
	private int rollNumber;
	private String name;
	public void setData(int r,String n) {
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
		student s=new student();
		s.setData(101,"Anu");
		s.display();

	}

}
