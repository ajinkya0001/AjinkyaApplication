package MultiThreading;

public class MTbyInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dengue d = new Dengue();
		
		Thread t1 = new Thread(d);
		Thread t2=  new Thread(d);
//		t1.start();       // dont call start method more than one time for one thread it will throws an exception IllegalThreadStateException
		t1.setName("Mos-1");
		t2.setName("Mos-2");
		
		
		t1.start();
		t2.start();
	}

}


class Dengue implements Runnable{
	synchronized void decreasedPlatelets() {
		for(int i = 1; i<=5; i++) {
			System.out.println("Decreasing the Platelets!!" + Thread.currentThread().getName());
		}
	}
	
	public void run() {
		decreasedPlatelets();
	}
}




/*
 * MULTI-THREADING BY IMPLEMENTING RUNNABLE INERFACE
 * 
 * 1] Implement the class by runnable interface
 * 2] Write the independent task in one method
 * 3] override the run() method and call the independent task method inside this
 * 4] create the Object of Thread t
 * 5] then Invoke the run method by calling the t1.start() method 
 * 
 * 
 * IMPLEMENTING The multi-threading is easy by using the Implementing the runnable interface
 * because we there is no need to create multiple class 
 * 
 * instead of that we create the multiple object of the Thread class 
 * 
 * Exception in thread "main" java.lang.IllegalThreadStateException
	at java.base/java.lang.Thread.start(Thread.java:1517)
	at MultiThreading.MTbyInterface.main(MTbyInterface.java:16)  
	
	getting above exception because of the Calling start() method more than one time for same thread
	
 * 
 * */
 