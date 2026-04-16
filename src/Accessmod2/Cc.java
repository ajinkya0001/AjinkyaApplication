package Accessmod2;

import Accessmod1.Aa;

public class Cc extends Aa{

	void m1() {
		System.out.println(a);        // public accessible
		System.out.println(b);     // protected access for extends the class 
//		System.out.println(c);   // default not accessible for another package if the class is extended then also not accessible
//		System.out.println(d);    // private not accessible
	}
	
//	Aa a3 = new Aa();     // not possible here also we cannot create a object of class Aa inside this Class Cc extends but this is in the different package

}
