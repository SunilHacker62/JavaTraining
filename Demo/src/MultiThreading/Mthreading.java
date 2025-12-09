package MultiThreading;

public class Mthreading extends Thread{
	
	public void run() // step 1 define a thread
	{
		System.out.println("Begin of child thread");
		m1();
		System.out.println("End of child thread");
	}
	void m1()
	{
		System.out.println("Begin of m1");
		m2();
		System.out.println("End of m1");
	}	
	void m2()
	{
		System.out.println("Begin of m2");
		System.out.println("End of m2");
	}
}

