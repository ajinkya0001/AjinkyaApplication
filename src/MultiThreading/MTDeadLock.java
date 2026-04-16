package MultiThreading;

public class MTDeadLock extends Thread{
	
	static Thread mt;           //  static Thread type Variable is get Created
	public void run() {
		try {
			mt.join();                   //  calling that mt.join() for keep child thread in Waiting state
 		for(int i =0; i<5; i++) {
			System.out.println(currentThread().getName() + " Thread Is Executing" + i);
		}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getPriority());
		mt = currentThread();
		
		MTDeadLock d = new MTDeadLock();
		d.setName("Child");
		d.start();
		d.join();      // this is for Main thread is in Waiting Condition
		
		currentThread().setName("Main");
		for(int i = 0; i<5; i++) {
			System.out.println(currentThread().getName() + " Thread Is Executig " + i);
		}
	}

}

 
//   DEAD LOCK
/*  Dead Lock is the concept in which two threads are waiting for each other to complete the execution first
 * one is waiting for another to release the resources and another is waiting to first them to release the resources 
 * both are in waiting state
 * program is not showing any out put but program is in running state we don't know when it stops
 * 
 * 
 * */
 