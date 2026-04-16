package AbstractPack;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Plane p = new Plane();     // not allowed to create an object 
		
		
		CargoPlane cg = new CargoPlane();       // here abstract class constructor get called
		JetPlane jp = new JetPlane();
		
		Plane p = new CargoPlane();          // taking the reference of the abstract plane class
		
		Airport a = new Airport();
		a.allowPlane(cg);
		a.allowPlane(jp);
		
		System.out.println(cg.a);      // accessing instance variable of the abstract class
		
		jp.show();            // accessing method by using subclass object 
		 
		Plane.display();      // accessing static method by using subclass object of abstract class
		
		
	}

}
abstract class Plane{                     // mandatory to made it abstract class
	
	int a = 10;                        // we can declare variable inside it abstract class 
	static int b = 100;						// we can declare  static variable inside it abstract class 
	abstract void takeOf();       
	
	abstract void fly();
	
	abstract void land();
	
	// normal method
	void show() {
		System.out.println("Normal Method of abstarct class");             
	}
	
	// static method 
	static void display() {                // we can declare static method  inside it abstract class 
		System.out.println("B = " + b);
		System.out.println("Static method inside Abstract class");
	}
	
	// Constructor :
	Plane(int a){
		System.out.println(a);
		System.out.println("Abstract Class Plane : COnstructor get called");
	}
}

class CargoPlane extends Plane{
	@Override
	void takeOf() {
		System.out.println("CG take Of");
	}
	
	@Override
	void fly() {
		System.out.println("CG Flying");
	}
	void land() {
		System.out.println("CG landing");
	}
	
	public CargoPlane() {
		super(10);
		// TODO Auto-generated constructor stub
	}
}
class JetPlane extends Plane{
	void takeOf() {
		System.out.println("Jet take Of");
	}
	
	void fly() {
		System.out.println("Jet Flying");
	}
	void land() {
		System.out.println("Jet landing");
	}
	
	public JetPlane() {
		// TODO Auto-generated constructor stub
		super(90);
	}
}


class Airport{
	void allowPlane(Plane ref) {
		ref.takeOf();
		ref.fly();
		ref.land();
	}
}





/*   Abstarction
 * 
 * IN THE ABSTRACTION WE GIVE ANY ABSTRACT METHOD IN ANY CLASS WEE NEED TO MAKE THAT CLASS ABSTRACT
 *  THIS IS MANDATORY TO THIS OTHERWISE IT WILL SHOW ERROR : The abstract method takeOf in type Plane can only be defined by an abstract class
 *  
 *  ANY ABSTRACT CLASS CAN HAVE AT LEAST ONE ABSTRACT METHOD 
 *  
 *  WE CANNOT CREATE AN OBJECT OF THE ABSTRACT CLASS IT THROWS AN ERROR : Cannot instantiate the type Plane
 *  
 *  WE CAN USE THE REFERENCE OF THE ABSTRACT CLASS
 * 
 * 	IF WE GIVE THE ABSTRACT METHOD IN THE ABSTRACT CLASS WE NEED TO GIVE THE IMPLEMENTATION FOR THAT METHOD INSIDE
 * ITS SUB CLASS IT IS COMPULSARY TO GIVE THE IMPLEMENTATION
 * 
 * ABSTRACT METHODS DOES NOT HAVE BODY ONLY DECLARATION IS THERE IMPLEMENTATION IS INSIDE ITS SUBCLASS
 * 
 * WE CAN INHERIT THE ABSTRACT METHOD 
 * 
 * WE CAN OVERRIDE IT IN THE SUBCLASS AND GIVE THE IMPLEMENTATION
 * 
 * WE CAN DECLARE THE INSTANCE VARIABLES INSIDE THE ABSTRACT CLASS :  WE CAN ACCESS IT BY USING THE SUBCLASS OBJECT OF THAT SUPER CLASS
 * 
 * ALSO WE CAN DECLARE THE NORMAL METHOD OR CONCREAT METHODS INSIDE THE ABSTRACT CLASS : WE CAN ACCESS IT BY USING OBJECT OF THAT SUBCLASS CLASS
 * 
 * WE CAN DECLARE THE STATIC METHOD AND STATIC VARIABLES INSIDE ABSTRACT CLASS : 
 * 
 * WE CAN CREATE OR WRITE THE CONSTRUCTOR OF THE ABSTRACT CLASS AND THAT CONSTRUCTOR 
 * 
 * THAT CONSTRUCTOR WILL GET CALLED WHEN WE CREATE AN OBJECT OF THE SUB CLASS
 * 
 * 
 * 
 * */
 