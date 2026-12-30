package oops;

 class car {
	 String colour="Red";
	 int speed=0;
	 void accelerate() {
		 speed=speed+20;
	 }
	 void brake() {
		 speed=0;
	 }
	 void display() {
		 System.out.println("colour:"+colour);
		 System.out.println("speed:"+speed);
	 }
	 public static void main(String[]arg) {
		 car c=new car();
		 c.display();
		 c.accelerate();
		 c.display();
		 c.brake();
		 c.display();
	 }

}
