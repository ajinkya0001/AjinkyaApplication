package Accessmod1;

public class Bb extends Aa{
	void m1() {
		System.out.println(a); // public accessible 
		System.out.println(b);    // accessible 
		System.out.println(c);
//		System.out.println(d);       // this is private hence error Bcoz private will be accessible into same class
	}
	
	// protected constructor of class Aa now we are try to create object of class Aa 
	Aa a = new Aa();       // this is working bcoz class Bb is extending the class Aa and also in same package thats why this is working
}
