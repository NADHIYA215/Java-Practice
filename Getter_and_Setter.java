package oops;
class student{
	private int age;//this.age
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
}
public class Getter_and_Setter {

	public static void main(String[] args) {
		student s=new student();
		s.setAge(22);
		System.out.println(s.getAge());
		
	

	}

}
