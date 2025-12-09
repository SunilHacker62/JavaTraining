package MultiThreading;

public class Abc extends Thread {
	
	 public void run() {
	        System.out.println(getName() + " Priority → " + getPriority());
	    }
	}

	public class PriorityExample {
	    public static void main(String[] args) {
	        Worker t1 = new Worker();
	        Worker t2 = new Worker();

	        t1.setPriority(Thread.MAX_PRIORITY);
	        
	        t2.setPriority(Thread.NORM_PRIORITY);
	 //       t2.setPriority(Thread.MIN_PRIORITY);

	        t1.start();
	        t2.start();
	    }

}
