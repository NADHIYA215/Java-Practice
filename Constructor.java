package oops;
class Student{
	String name;
	int rollNum;
	Student(){
		name="Nadhiya";
		rollNum=136;
	}
	void display() {
		System.out.println("Name:"+name);
		System.out.println("RollNumber:"+rollNum);
	}
}

public class Constructor {

	public static void main(String[] args) {
		Student s=new Student();
		s.display();

	}

}
