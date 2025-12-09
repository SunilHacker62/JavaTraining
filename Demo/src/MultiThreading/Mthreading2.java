package MultiThreading;

public class Mthreading2 extends Mthreading {
	
	public static void main(String[] args)
	{
		System.out.println("Begin main");
		Mthreading2 mt = new Mthreading2(); // step 2 create a child thread or user thread
		mt.start(); // step 3 start the thread
		System.out.println("Back in main");
		System.out.println("End main");
	}

}
