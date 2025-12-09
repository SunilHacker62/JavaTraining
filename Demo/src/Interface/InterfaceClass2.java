package Interface;

public class InterfaceClass2 implements Interface1 {
	
	public void m1() {
		System.out.println("iam interface method");
	}
	
	public static void main(String[] args) {
		
		InterfaceClass2 i = new InterfaceClass2();
		i.m1();
	}

}
