package newpackage;


class Parent{
	static void drink() {             
		System.out.println("Parent Drink Rum");
	}
}
public class Child {
	static void drink() {
		System.out.println("Son Drink Tea");
		Parent.drink();      // this works 
		// drink();    // this is stack overflow error
	}
	public static void main(String[] args) {
		drink();
		Parent.drink();
	}
}


/**
 * static method can be inherited but not overriden if we write the @ override then it will
 * throws an error bcoz not allowed
 * 
 * thats why we are declaring same name same type all same syntax in subclass
 * but there it created a subclass specific methos after calling directly it give the output of the 
 * subclass method if we need to access ther parent class method then call it with 
 * parent class name followed by . operator
 * 
 * */
 