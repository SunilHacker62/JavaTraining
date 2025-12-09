package this_keyword;

public class PassingScope1 {
	
	int a;
	int b;
	
	void add (int a, int b) {
		
		this.a = a;
		this.b = b;
	}
	
	void sum () {
		System.out.println(a+b);
	}
	
	public static void main(String[] args) {
		
		PassingScope1 p = new PassingScope1();
		p.add(4, 5);
		p.sum();
		
	}

}
