package oopspackage;

public class initializeInstance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Instance I1 = new Instance();
		I1.b = 12; // another way 2  initialize
		System.out.println("Value of B : " + I1.b);
		I1.Display();
		Instance I2 = new Instance();
		I2.Display();
		System.out.println("Value of B : " + I2.a + " " + I2.b);
	}
}
class Instance{
	int a = 23;   // this is one way to initialize the instance 
	int b;
	// Blocks : 
	{
		System.out.println("IB-1");
		b=25;
	}
	{
		System.out.println("IB-2");
		System.out.println(a + " " + b);
	}
	{
		System.out.println("IB-3");
		a = 78;
		b = 85;
	}
	void Display() {
		System.out.println(a + " " + b);
	}
}