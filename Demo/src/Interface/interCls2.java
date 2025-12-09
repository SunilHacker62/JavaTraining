package Interface;

public class interCls2 extends InterCls {
	
	 void insideinterface() {
		System.out.println("Interface Method");
	}
	
	public static void main(String[] args) {
		interCls2 i = new interCls2();
		i.insideinterface();
		i.l1();
		
	}

}
