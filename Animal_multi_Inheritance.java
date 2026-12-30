package oops;
class Animal{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog is braking");
	}
}
class puppy extends Dog{
	void weep() {
		System.out.println("Puppy weeping");
	}
}

public class Animal_multi_Inheritance {

	public static void main(String[] args) {
		puppy p1=new puppy();
		p1.weep();
		p1.bark();
		p1.eat();

	}

}
