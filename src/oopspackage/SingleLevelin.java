package oopspackage;

public class SingleLevelin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B b = new B();
		b.display();
		b.display1();
	}

}

class A{
	void display() {
		System.out.println("Class A");
	}
}
class B extends A{
	void display1() {
		System.out.println("this is the example of single level inheritance");
	}
}
