package MultiThreading;

public class MTWaitNotify {

	public static void main(String[] args) {
		
		Transaction t =  new Transaction();
		
		Person1 p1 = new Person1(t);
		Person2 p2 = new Person2(t);
		
		p1.start();
		p2.start();
		
	}

}


class Transaction{
	double bal= 10000;
	synchronized void doPay(double amt) {
		if(bal>amt) {
			bal = bal-amt;
			System.out.println("Payment Successful");
		}else {
			System.out.println("Insufficiet Balance");
			System.out.println("Waiting for the Deposite");
			try {
				wait();   //  going to sleep until another thread not call notify()
				System.out.println("Amount Credited");
				
				if(bal>amt) {
					bal = bal -amt;
					System.out.println(amt + " Withdrawn From Account");
					System.out.println("Payment Successful");
					System.out.println("Balance : " + bal);
				}else {
					System.out.println("Insufficeent Balance");
				}
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		
	}
	
	
	synchronized void sendMoney(double amt) {
		if(amt>0) {
			bal = bal + amt;
			System.out.println("Amount Deposited : " + amt);
			notify();       // now this will call the another thread to activate and do payment money is credited 
			System.out.println("Balance : "  + bal);
		}else {
			System.out.println("Invalid Amount");
		}
	}
}


class Person1 extends Thread{
	Transaction t;
	public Person1(Transaction ref) {
		t =  ref;
	}
	
	public void run() {
		t.doPay(15000);
	}
}


class Person2 extends Thread{
	Transaction t;
	public Person2(Transaction ref) {
		t =  ref;
	}
	
	public void run() {
		t.sendMoney(6000);
	}
}


//Person1 wants to pay, but doesn’t have enough money.
//
//So, Person1 waits.
//
//Person2 deposits money and notifies Person1.
//
//Person1 wakes up, checks balance again, and completes payment.



/*   wait() and notify()
 *  here in the above code firstly we doo the Multi-threading  by extends the Thread class
 *  
 *  in this code one person go to do Payment but his account has not enough balance hence
 *   the transaction is not possible i.e for that one another person will send the money to that account so that person one 
 *   will do the payment 
 *   
 *   this process is done by using the wait and notify method because 
 *   
 *   Person one is doing payment but account has not sufficient balnce so we use the Wait wait() call this method 
 *   so that the person1 thread goes to sleep for some time until the more money is get added into account 
 *   
 *   not Simultaneously the first thread is executing so person2 is not executing until the person1 is not goin to wait 
 *   for this we use the synchronized keyword to lock the resource for the one thread 
 *   no after wait method calling inside the person1 it throws an inturrptedException hence we need to surround it by try and catch block 
 *   no after wait() person1 thread goes to waiting and again thread 2 i.e person2 is sending money to that account for increase the balance
 *   after sending the money this thread this will call the notify() method so this method is use to activate the sleeping thread person1 
 *   then person1 again ready to do the transaction
  * 
 * 
 * */

