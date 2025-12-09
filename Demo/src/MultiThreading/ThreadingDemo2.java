package MultiThreading;

public class ThreadingDemo2 extends ThreadingDemo {
	
	public static void main(String[] args)
	{
		System.out.println("Begin main");
		ThreadingDemo t = new ThreadingDemo(); // step 2 create a child thread or user thread
		t.start(); // step 3 start the thread
		
		for (int i = 0; i < 10; i++) {
		 System.out.println("sdfas"+i); 	
		}
		System.out.println("Back in main");
		System.out.println("End main");
	}

}
