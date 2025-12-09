package ThrowAndThrows;

public class Demo2 {
    public static void main(String[] args) {
        try {
            Demo1 d = new Demo1();
            d.method1();   // starting point of call chain
        }
        catch (Exception e) {
            System.out.println("Exception handled in main: " + e.getMessage());
        }

        System.out.println("Program continues normally...");
    }
}
