package Exception_handling;

public class NestedTryCatch {
	
	public static void main(String[] args) {
		
		try {
			try {
				
				System.out.println("Hello Sunil");
				System.out.println(6 / 2);
				System.out.println("Sunil");
				int a[] = { 10, 20, 30, };
				System.out.println(a[0]);
				System.out.println(a[1]);
				System.out.println(a[2]);
				System.out.println(a[3]);
			}catch (ArithmeticException e) {

				System.out.println("Arithematic raised"+" "+ e);
			}
		} catch (Exception e) {
			System.out.println("Exception handled"+" "+ e);
		}
	}

}
