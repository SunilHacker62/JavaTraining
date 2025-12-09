package super_keyword;

public class Child extends Parent {
	
	int a = 10;
	int b = 20;
	
	void add (int a, int b) {
		
		System.out.println(a+b);
		System.out.println(this.a+this.b);
		System.out.println(super.a+super.b);

	}
	
	public static void main(String[] args) {
		
		Child c = new Child();
		c.add(100, 200);
	}

}
