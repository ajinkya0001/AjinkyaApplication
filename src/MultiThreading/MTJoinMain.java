package MultiThreading;

public class MTJoinMain extends Thread{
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
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getPriority());
		
		mt = currentThread();                    //  assign that mt static Variable to current Thread 
		
		MTJoinMain t = new MTJoinMain();
		
		t.setName("Child");
		t.start();
		
		currentThread().setName("Main");
		for(int i = 0; i<5; i++) {
			System.out.println(currentThread().getName() + " Thread Is Executig " + i);
		}
	}

}


/*   JOIN method used for Keep child In waiting state and Main is executed first
 * 
 * here This Procedure is used for First Execute the main thread then Child Thread will get executed
 *  
 *  Steps
 *  1]  Create static Thread type Variable inside class
 *  2] Assign that Variable to currentThread() mt = currentThread() to indicate the current Main Thread
 *  3] call join method inside child thread run method by using that static mt.join() to keep child thread in waiting state
 *  4] surround that mt.join();  with try and catch it throws InterruptedException 
 *  
 *  
 * 
 * 
 * */
 