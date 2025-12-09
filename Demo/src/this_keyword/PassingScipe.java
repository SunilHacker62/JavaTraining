package this_keyword;

public class PassingScipe {
	
	int a;
	int b;
	
	void num (int c, int d) {
		
		a = c;
		b = d;
		
	}
	
	void add () {
		
		System.out.println("the num is "+(a+b));
	}
	
	public static void main(String[] args) {
		
		PassingScipe p = new PassingScipe();
		p.num(2, 3);
		p.add();
		
	}

}
