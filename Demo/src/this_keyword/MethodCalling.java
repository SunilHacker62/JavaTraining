package this_keyword;

public class MethodCalling {
	
	void n1 () {
		n2();
		System.out.println("n1");
	}
	
	void n2 () {
		System.out.println("n2");
	}
	
	public static void main(String[] args) {
		
		MethodCalling m = new MethodCalling();
				m.n1();
		
	}

}
