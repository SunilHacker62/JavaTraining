package Interface;

public class InterfcClass3 extends InterfcCls3 implements Interfc1, Interfc2 {
	
	public void p1() {
		System.out.println("Iam Interface 1 Method");
	}
	
	public void p2() {
		System.out.println("Iam Interface 2 Method");
	}
	
	public static void main(String[] args) {
		
		InterfcClass3 i = new InterfcClass3();
		i.p1();
		i.p2();
		i.p3();
	}

}
