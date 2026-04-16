package MultiThreading;
import java.util.Scanner;

public class MTDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(Thread.currentThread().getName());
		Banking b = new Banking();
		b.setName("Banking Thread");
		b.start();
		Printing p = new Printing();
		p.setName("Printing Thread");
		p.start();
		Adding a = new Adding();
		a.setName("Adding Thread");
		a.start();
		
		
		System.out.println("Main Executed");
	}

}
class Banking extends Thread{
	public void run() {
		banking();
	}
	
	void banking() {
		Scanner sc = new Scanner(System.in);
		System.out.println(Thread.currentThread().getName());
		System.out.println("Enter Name of Bank : ");
		String name = sc.nextLine();
		System.out.println(name);
	}
}



class Printing extends Thread{
	public void run() {
		printing();
	}
	
	void printing() {
		System.out.println(Thread.currentThread().getName());
		for(int i = 0; i<5; i++) {
		System.out.println("Pentagon");
		try {
			Thread.sleep(2000);           //  this will executing the paralle after 2 sec 2000 == 2sec, 200 : 2 millisec, 20 : 2nanosec
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		
	}
}

class Adding extends Thread{
	
	public void run() {
		adding();
	}
	
	void adding() {
		System.out.println(Thread.currentThread().getName());
//		int a = 10, b = 2;           // this will get run normally nut if here exception is get occurred then other remaining thread no tget affected
		// it is possible to run remaining threads bcoz it does not depends on each other 
		
		
		try {
			int a = 10, b = 0;
			int c = a + b;
			System.out.println("Addition : " + c);
		}
		catch(ArithmeticException e) {
			System.err.println(e.getMessage());
		}
	}
}


/*`			MUlTITHREADING EXAMPLE 
 * 
 * 	Process
 * 1] Identify the independent task and define it in separate class
 * 2] Extend that class to the Tread Class 
 * 3] inside that OVERRIDE the run method in inside that method we need to call the task method 
 * 4] In Main create a object of that then call it by using the obj.start() method 
 * 
 * 
 * If we want delay in output use Thread.sleep(2000) this will display the output after some delay 
 * this sleep() this throws an exception this is CHECKED exception compiler forces to handle it 
 * this need to be handled we need to handle it by using the try and catch block 
 * At same time running this all remaining threads are not waiting it will be get
 * executed then this thread will run same time simultaneously thread runs this is the benefit of the MultiThreading 
 * we don't need to wait for one thread process completion 
 * 
 * As same as If one class or thread is having an exception then also it doesn't affect the other
 * it will throws the exception but remaining thread it will get executed then 
 * 
 * PC REGISTER provide the each thread dife
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * */







