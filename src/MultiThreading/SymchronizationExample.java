package MultiThreading;

public class SymchronizationExample {
	
	public static void main(String[] args) {
		Tablemain tm = new Tablemain();
		
		Thread1 t1 = new Thread1(tm);
		Thread2 t2 = new Thread2(tm);
		
		t1.setName("aaai");
		t2.setName("Baap");
		t1.start();
		t2.start();
	}

}


class Tablemain{
	synchronized void printTable(int n) {
		for(int i =1; i<=10; i++) {
			System.out.println(n + " X " + i + " = " + (n*i));
		}
	}
}

class Thread1 extends Thread{
	Tablemain t1;
	Thread1(Tablemain ref){
		t1 = ref;
	}
	@Override
	public void run() {
		System.out.println(t1);
		t1.printTable(5);
	}
}
class Thread2 extends Thread{
	Tablemain t2;
	Thread2(Tablemain ref){
		t2 = ref;
	}
	@Override
	public void run() {
		System.out.println(t2);
		t2.printTable(3);
	}
}