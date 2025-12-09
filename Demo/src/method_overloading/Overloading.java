package method_overloading;

public class Overloading {
	
	void add(int a, int b) {
		int c = a+b;
		 System.out.println("add"+c);
	}
	void name (String c) {
		System.out.println(c);
	}
	void print() {
		System.out.println("iam Don");
	}
	
	public static void main(String[] args) {
		 
		Overloading o = new Overloading ();
		o.add(2, 3);
		o.name("sunil");
		o.print();

	}

}
