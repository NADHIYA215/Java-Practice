package oii;
class Animal{
	void eat() {
		System.out.println("Animal is eating");
	}
	
}
class Dog1 extends Animal{
	void bark() {
		System.out.println("Dog is barking");
		
	}
	
}
class Cat extends Animal{
	void meow() {
		System.out.println("Meow meow");
	}
	
}
class puppy extends Dog1{
	void weep() {
		System.out.println("puppy is weeping");
	}
	
}
public class Hybrid_Inheritance {

	public static void main(String[] args) {
		puppy p=new puppy();
		p.eat();
		p.weep();
		Cat c=new Cat();
		c.eat();
		c.meow();
		

	}

}
