package oops;
class student_1{
	String name;
	int age;
	student_1(){
		name="Nadhiya";
		age=19;
		
	}
	void display() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
	}
}

public class Default_constructor {

	public static void main(String[] args) {
		student_1 c=new student_1();
		c.display();
		

	}

}
