package oii;
class Vehicle{
	String brand;
	int speed;
	void start() {
		System.out.println("Vehicle is started");
	}
	
}
class car extends Vehicle{
	String model;
	
	void display() {
		System.out.println("Brand:"+brand);
		System.out.println("speed:"+speed);
		System.out.println("Model:"+model);
		
	}
	
}

public class vehicle_Inheritance {

	public static void main(String[] args) {
		car c=new car();
		c.brand="TATA";
		c.speed=120;
		c.model="Nexon";
		c.start();
		
		c.display();

	}

}
