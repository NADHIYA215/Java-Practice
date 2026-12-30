package oii;
class Animal{
	void eat() {
		System.out.println("Animal is eating");
	}
	
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog is barking");
	}

}


public class Single_Inheritance {

	public static void main(String[] args) {
		Dog p=new Dog();
		p.eat();
		p.bark();
		
		
	

	}

}
