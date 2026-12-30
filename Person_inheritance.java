package oii;
class person1{
	String name;
	int age;
	
	
}
class Student extends person1{
	int rollNo;
	int marks;
	void display() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("RollNo:"+rollNo);
		System.out.println("Marks:"+marks);
		
	}
	
}
public class Person_inheritance {

	public static void main(String[] args) {
		Student s=new Student();
		s.name="Nadhiya";
		s.age=19;
		s.rollNo=136;
		s.marks=98;
		s.display();
	

	}

}
