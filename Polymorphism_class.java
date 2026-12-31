package poly;
class Animal{
	void sound() {
		System.out.println("Animal make sound");
	}
}
class Dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat extends Animal{
	void sound() {
		System.out.println("Meow meow");
		
	}
}
public class Polymorphism_class {

	public static void main(String[] args) {
		Animal a;
		a=new Dog();
		a.sound();
		a=new cat();
		a.sound();
		

	}

}
