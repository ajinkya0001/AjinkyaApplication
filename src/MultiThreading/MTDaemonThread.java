package MultiThreading;

import java.util.Scanner;

public class MTDaemonThread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MsWord m = new MsWord();
		
		Thread t1 = new Thread(m);
		Thread t2 = new Thread(m);
		Thread t3  = new Thread(m);
		
		t1.setName("TypeThread");
		t2.setName("SpellThread");
		t3.setName("AutoCorrectThread");
		
		t2.setDaemon(true);             //  THIS METHOD IS USED TO SET THE DAEMON THREAD IN WORKING STATE 
		t3.setDaemon(true);             //  ALWAYS TRY TO WRITE THIS setDaemon() MWTHOD BEFORE THE START() EMYHOD
		
		t1.start();
		t2.start();
		t3.start();
	}

}


class MsWord implements Runnable{
	void typing() throws InterruptedException{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the liness U want to Write : "); int line = sc.nextInt();
		
		for(int i = 0; i<line; i++) {
			System.out.println("Typing....");
			Thread.sleep(5000);          //  HERE WE USE THIS SLEEP() METHOD BCOZ OF THE WE CAN SLOW DOWN THE EXECUTION AND SEE THE OUTPUT PROPERLY
		}  
	}
	
	void spellCheck() throws InterruptedException{
		for(; ; ) {      				// HERE THIS METHOD IS SUPPORTING METHOD JUST LIKE DAEMON HENCE WE PUT THAT METHOD IN INFINITE ITERATION HENCE WE CAN SEE AFTER MAIN THREAD EXCUTION GET COMPLETED THIS 
										// THIS THREAD CUT OFF IN THE MIDDLE AFTER DONE OF EXECUTION OF MAIN THREAD HECE WE PUT IT IN INFINIT 
			System.out.println("Spelling Checking");
			Thread.sleep(5000);
		}
	}
	
	void autoCorrecting() throws InterruptedException {
		for( ;  ; ) {
			System.out.println("AutoCorrect : ");
			Thread.sleep(5000);
		}
	}
	
	@Override
	public void run() {
		try {              
			if(Thread.currentThread().getName().equals("TypeThread")) {
				typing();
			}
			else if(Thread.currentThread().getName().equals("SpellThread")) {
				spellCheck();
			}
			else {
				autoCorrecting();
			}
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
}