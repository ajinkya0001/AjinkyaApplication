package MultiThreading;

public class MTSyncronization {

	public static void main(String[] args) throws InterruptedException {

		Table t = new Table();  //  table function are try to access by the 2 threads now 
		
		Sheela s = new Sheela(t);
		Ananya a = new Ananya(t);
		s.start();
		a.start();
	}

}


class Sheela extends Thread{
	Table t;
	Sheela(Table ref){
		t = ref;
	}
	public void run() {
		System.out.println(Thread.currentThread().getName());
		System.out.println(t);
		t.printTable(8);
	}
}

class Ananya extends Thread{
	Table t;
	Ananya(Table ref){
		t = ref;
	}
	public void run() {
		System.out.println(Thread.currentThread().getName());
		System.out.println(t);
		t.printTable(9);
	}
}

class Table{
	synchronized void printTable(int n) {         //  here we use the Synchronized because the 2 threads are trying to access this method then 
		for(int i = 1; i<=10; i++) {            //  after this Synchronized keyword it will accessible for any one at a time
			System.out.println(n + " X " + i + " = " + n*i);
		}
	}
}


///  SYNCHRONIZATION
/*
 * It is used to activate the lock system to the resources
 * When multiple threads run at the same time, they may try to access and modify the same resource (like a variable, file, or object).
	If they do it without control, it causes problems like inconsistent or wrong results.
 * 
 * Synchronization is a way to control the access of multiple threads to shared resources.
 * It makes sure that only one thread can use the resource at a time.
 * 
 * It can be applied to:

 * Methods (synchronized method)

 * - Blocks (synchronized block inside a method)
 * 
 * 
 * if we not use the synchronized keyword then we will get the messy output 
 * No pridiction we can done for the output it will be like mixed of both thread
 * 
 * 
 * */





