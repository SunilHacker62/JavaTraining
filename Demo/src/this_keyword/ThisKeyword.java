package this_keyword;

public class ThisKeyword {
	
	int a = 5;
	int b = 6;
	
	void add (int a, int b) {
		
		System.out.println(a+b);
		System.out.println(this.a+this.b);
	}
	
	public static void main(String[] args) {
		
		ThisKeyword t = new ThisKeyword();
		t.add(2, 1);
	}

}
