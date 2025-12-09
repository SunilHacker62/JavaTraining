package Exception_handling;

public class ArrayException {
	
	public static void main(String[] args) {
		try {

			System.out.println(6 / 2);
			System.out.println("Sunil");
			int a[] = { 10, 20, 30, };
			System.out.println(a[0]);
			System.out.println(a[1]);
			System.out.println(a[2]);
			System.out.println(a[3]);
		} catch (ArrayIndexOutOfBoundsException e) {

			System.out.println("Array index raised" + e);
		} catch (ArithmeticException e) {

			System.out.println("Arithematic raised" + e);
		}

	}

}
