package Encapsulation;

public class EncapsuChild extends Encapsu {
	
	public static void main(String[] args) {
		
		EncapsuChild e = new EncapsuChild();
		e.setA(30);
		int x = e.getA();
		System.out.println(x);
		
	}

}
