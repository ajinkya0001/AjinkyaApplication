package in.oopspackage2;

public class Child extends Parent {
	int age;
	// here if we extending this class fromits parent then if parent class is having parameterized of zero parameterized constructor
	// if the parent class is having zero parameterized construc then this will not showing any error but if parent class is having parameter constructor
	//  then we need to declare here on constructor whose having Super calling method with Parameter
	
//	Child(String nm, int ag){
////		super("String");    // this work when we not pass para to child constructor
//		super(nm);
//		age = ag;
//		System.out.println("Child Constructor : ");
//	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Child c1 = new Child("Ajinkya", 45);
		Child c1 = new Child();
		System.out.println("NAme is : "  + c1.name);
	}

}



/**
 * IF we do not define any constructor in child class then we need to create ane zero parametrized constructor inside Parent or No any constructor with parameter is ther
 * 
 * 
 */
