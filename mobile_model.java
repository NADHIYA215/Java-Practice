package oops;
class Mobile{
	private String brand;
	private String model;
	private double price;
	public void setData(String b,String m,double p) {
		this.brand=b;
		this.model=m;
		this.price=p;
		
	}
	public String getbrand() {
		return brand;
		
		
	}
	public String getModel() {
		return model;
	}
	public double getPrice() {
		return price;
	}
	
	
}


public class mobile_model {

	public static void main(String[] args) {
		Mobile m=new Mobile();
		m.setData("vivo","Y56",20000);
		System.out.println("Brand:"+m.getbrand());
		System.out.println("Model:"+m.getModel());
		System.out.println("price:"+m.getPrice());

	}

}
