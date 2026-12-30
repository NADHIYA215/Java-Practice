package oii;
class Grandfather{
	int house=1;
}
class Father extends Grandfather{
	int car=1;
}
class Son extends Father{
	int bike=1;
	void display() {
		System.out.println("House:"+house);
		System.out.println("Car :"+car);
		System.out.println("Bike:"+bike);
	}
	
}


public class Multilevel_person_inheritance {

	public static void main(String[] args) {
		Son s=new Son();
		s.display();

	}

}
