package MultiThreading;

import java.util.Scanner;

public class MTMainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Addition a = new Addition();
		PrintChar p = new PrintChar();
		PrintNo n = new PrintNo();
		
		Thread t1 = new Thread(a);
		Thread t2 = new Thread(p);
		Thread t3 = new Thread(n);
		
		t1.start();
		t2.start();
		t3.start();
	}

}


class Addition implements Runnable{
	public void run() {
		System.out.println("Adding Start");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A: ");
		int a = sc.nextInt();
		System.out.println("Enter b : ");
		int b = sc.nextInt();
		int c = a + b;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(c);
		
		System.out.println("Adding Executed");
	}
}


class PrintChar implements Runnable{
	public void run() {
		System.out.println("Char Print Start");
		for(int i=65; i<=75; i++) {
			System.out.println((char)i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		System.out.println("Char print end");
	}
}


class PrintNo implements Runnable{
	public void run() {
		System.out.println("No Print start");
		for(int i =1; i<=10; i++) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		System.out.println("No print End");
	}
}





