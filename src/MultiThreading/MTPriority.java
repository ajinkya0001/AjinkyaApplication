package MultiThreading;

public class MTPriority {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent p = new Parent();
		Child c =  new Child();
		p.setName("Parent Thread");
		c.setName("Child Thread");
		System.out.println(Thread.currentThread().getPriority());
		
		p.start();
		c.start();
	}

}


class Parent extends Thread{
	public void run() {
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		System.out.println("Parent Start");
		Thread.currentThread().setPriority(MAX_PRIORITY);
		for(int i=1; i<=4; i++) {
			System.out.println("Parent");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Parent end");
	}
}


class Child extends Thread{
	public void run() {
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		Thread.currentThread().setPriority(MAX_PRIORITY);
		System.out.println("Child Start");
		for(int i = 1; i<=5; i++) {
			System.out.println("Child");
		}
		System.out.println("Child end");
	}
}


