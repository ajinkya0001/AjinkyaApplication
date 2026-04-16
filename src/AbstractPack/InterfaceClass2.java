package AbstractPack;

public class InterfaceClass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A a = new C();
		
		a.m();
		
		B b = new C();
		b.m();
//		b.m1(); 
		
		C c = new C();
		c.m();
		c.m1();
	}

}
// multiple inheritance

interface A{
	void m();
}

interface B{
	void m();
}

class C implements A,B{
	public void m() {
		System.out.println("Overriden by the C class");
	}
	
	void m1() {
		System.out.println("Sub class Specific method ");
	}
}

/*
 * 	MULTIPLE INHERITANCE IS POSSIBLE BY USING INTERFACE BCOZ THE
 * 
 * INTERFACE DOES NOT EXTENDS THE OBJECT CLASS
 * THERE IS NO DIAMOND PROBLEM 
 * ALSO NOT IMPLEMENTED METHOD 
 * 
 * CHILD CLASS GET EXTENDS FROM THE OBJECT CLASS HENCE THIS WILL BE CALL THE OBJECT CLASS
 * CONSTRUCTOR BY USING THE DEFAULT  CONSTRUCTOR 
 * 
 * 
 * 
 */
 