package oopspackage;

public class Constructor2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main Method");
		StudentData s1 = new StudentData();
		s1.display();
		StudentData s2 = new StudentData();
		s2.display();
		
		
		// Now user defined Parameterized constructor 
		BuyCar c1 = new BuyCar("Jeep","Cherokee", 4200);
		c1.display();
		
		BuyCar c2 = new BuyCar("Land Rover","RR sports", 4200);
		c2.display();
	}

}



class StudentData{
	String name; int id;
	
	Book b;    // this also instance variable without initialize OUTPUT will null
	
	public StudentData() {          // user defined without parameters
		System.out.println("Student constructor get called");
		name = "Ajinkya";
		id = 302;
		b = new Book(); // now here we initializing the Book b instance variable now if we print it we get address : [oopspackage.Book@5ca881b5]
		
		
	}
	void display() {
		System.out.println(name + " " + id + " "+ b);
		System.out.println(b.price);   // we can access the variable of the Book class also by b ref
	}
}
// INITIALIZE THE USER DEFINED VALUES USING THE ZERO PARAMETERIZED CONSTRUCTOR 
class Book{
	double price = 1200.0;
}


class BuyCar{
	String brand;
	String name;
	double engine;
	public BuyCar(String b, String nm, double eng) {
		brand = b;
		name = nm;
		engine = eng;
	}
	void display() {
		System.out.println("Car Information : Company : " + brand + " Name of car : " + name + " Engine spec : " + engine + " cc ");
	}
}







// user defined Constructor
// constructor without parameters : Disadvantage is Each and every object will get initialize with same data values
/*  For this is to not happening we have new parameterized constructor 
 * 
 * If we do not initialize Book b as instance variable is will get by default value as STRING (null) if we directly print it 
 * */


// Constructor with parameters 

/*
 * User Defined with parameter it is used to initialize the instance variables by giving the specific values according to object change : 
 * */
