package constructors;

public class InvokingConstructor {
	
	public InvokingConstructor() {
		
		this(3);
		System.out.println("constructor");
	}
	
	public InvokingConstructor(int a) {
		
		System.out.println("parameter constrctor"+a);
	}
	
	public static void main(String[] args) {
		
		@SuppressWarnings("unused")
		InvokingConstructor i = new InvokingConstructor();
		
	}
	

}
