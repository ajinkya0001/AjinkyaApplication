package AbstractPack;

public class InterfaceClassMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// way 1
		
//		Switch s1 = new Fan();
//		s1.on();
//		s1.increaseSpeed();               //  error
//		s1.decreaseSpeed();                // error
//		s1.off();
		
		// way 2
		
//		Regulator r1 = new Fan();
//		r1.on();                // error
//		r1.increaseSpeed();
//		r1.decreaseSpeed();
//		r1.off();          //  error
		
//		Fan f1 = new Fan();  // this works but no Upcasting is get achived
//		f1.on();
//		f1.increaseSpeed();
//		f1.decreaseSpeed();
//		f1.off();
//		
		
		
		// FOR UP-CASTING 
		
		FanCombine f1 = new Fan();
		f1.on();
		f1.increaseSpeed();
		f1.decreaseSpeed();
		f1.off();
		
	}

}

//1
interface Switch{
	void on();
	void off();
}
//2

interface Regulator{
	void increaseSpeed();
	void decreaseSpeed();
}

// 3  we can create a combine class to give the implementation for the all methods of both the interfaces

class FanCombine implements Switch, Regulator{
	public void on() {
		System.out.println("Turn On the FAN");
	}
	public void off() {
		System.out.println("Turn off the FAN");
	}
	
	public void increaseSpeed() {
		System.out.println("Increase the Speed");
	}
	
	public void decreaseSpeed() {
		System.out.println("Decrease the Speed");
	}
	
	void meth() {
		System.out.println("Fcombo Method");
	}
}

//4 creating the subclass extending this combine class and also implements the Switch And Regulator

class Fan extends FanCombine implements Switch, Regulator{
//	public void on() {
//		System.out.println("Turn On the FAN");
//	}
//	public void off() {
//		System.out.println("Turn off the FAN");
//	}
//	
//	public void increaseSpeed() {
//		System.out.println("Increase the Speed");
//	}
//	
//	public void decreaseSpeed() {
//		System.out.println("Decrease the Speed");
//	}
	
	
	// for Upcasting pupose we do 
}


//this is  subclass 



