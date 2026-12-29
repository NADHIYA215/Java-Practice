package oops;
class Employee{
	private int empId;
	private String name;
	private double salary;
	public void setData(int e,String n,double s) {
		this.empId=e;
		this.name=n;
		this.salary=s;
	}
	public int getId() {
		return empId;
	}
	public String getName() {
		return name;
	}
	public double getSalary() {
		return salary;
	}
	
}
public class employee_details {

	public static void main(String[] args) {
		Employee s=new Employee();
		s.setData(136, "Nadhiya", 50000);
		System.out.println("EmpId:"+s.getId());
		System.out.println("Name:"+s.getName());
		System.out.println("Salary:"+s.getSalary());
		

	}

}
