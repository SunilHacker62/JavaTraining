package method_overriding;

public class OverridingChild extends Overriding {
	
	void school() {
		
		System.out.println("My school");
	}
	
	public static void main(String[] args) {
		
		OverridingChild o = new OverridingChild();
		o.school();
		o.study();
	}

}
