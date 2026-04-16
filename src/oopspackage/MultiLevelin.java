package oopspackage;

public class MultiLevelin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Xc90 car1 = new Xc90();
		car1.Engine("Disel");
		car1.tyre("CEAT");
	}

}

// multilevel inheritance : one class extends another class and that class extends to one more class executing multilevel inheritance

class Car{
	void Engine(String engineType) {
		System.out.println("This company providing engine type : " + engineType);
	}
	void tyre(String tyreCom) {
		System.out.println("This car having tyre of : " + tyreCom);
	}
}
class Volvo extends Car{
	
}
class Xc90 extends Volvo{
	
}

