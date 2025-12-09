package Exception_handling;

public class ExceptionHandle {
	
	public static void main(String[] args) {
		
		try {
			System.out.println(10/0);
		}
		catch(Exception e) {
			System.out.println("Exception handled");
		}
	}

}
