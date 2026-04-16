package MultiThreading;

public class MTJoinMeth extends Thread {
	public void run() {
		System.out.println(Thread.currentThread().getName());
		for(int i = 0; i<5; i++) {
			
			System.out.println("Child Thread " + i);
		}
		
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.out.print("Priority Of Main Thread : ");
		System.out.println(Thread.currentThread().getPriority());
		MTJoinMeth m = new MTJoinMeth();
		m.setName("Dinga Thread");
		
		m.start();
		m.join();    //  join Main is waiting 
		
		
		Thread.currentThread().setName("MainThread");
		System.out.println(Thread.currentThread().getName());
		for(int i =0; i<5; i++) {
			System.out.println("Main Thread " + i);
		}
	}

}


// JOIN 
/*
 * here 2 threads are there 1] main 2] Child 
 * if we want to prevent or give some delay to execution of the particular thread then we use Join method
 * 
 *  Join method is method of thread class which is used to wait one thread for join the execution after one thread complete yhe Execution
 * 
 * IN the Above code we give the join method for child thread i.e the child thread will execute first then Main thread will get 
 * join the execution of executed later the child thread 
 * 
 * the Thread we want to keep in waiting condition inside that thread method we need to write the join()
 * 
 * 
 * */
