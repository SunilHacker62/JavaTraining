package super_keyword;

public class Child1 extends Parent1 {
	
	void m1 () {
		System.out.println("child m1");
	}
	
	void m2() {
		this.m1();
		super.m1();
		System.out.println("child m2");
	}
	
	public static void main(String[] args) {
		
		Child1 c = new Child1();
		c.m2();
		
	}

}
