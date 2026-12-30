package oops;
class dad {
	int money=2000;
	void showMoney() {
		System.out.println("Dad has Rs:"+money);
		 
		
	}
}
class Son extends dad{
	void useMoney() {
		System.out.println("Son is uses dad money");
	}
}

public class Single1_Inheritance {

	public static void main(String[] args) {
		Son s=new Son();
		s.showMoney();
		s.useMoney();
		
		

	}

}
