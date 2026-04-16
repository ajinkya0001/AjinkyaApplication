package oopspackage;

public class HierarchicalInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		VolvoCar c1 = new VolvoCar();
		c1.carName();
		c1.Engine("3400cc");
		Jeep j1 = new Jeep();
		j1.carname();
		j1.Engine("4000cc");
		j1.tyre("MRF");
	}

}

// hierarchical inheritance : One common super class having multiple subclasses

class CarType{
	void Engine(String engineType) {
		System.out.println("This company providing engine type : " + engineType);
	}
	void tyre(String tyreCom) {
		System.out.println("This car having tyre of : " + tyreCom);
	}
}
class VolvoCar extends Car{
	void carName() {
		System.out.println("Xc90 : Disel");
	}
}
class Jeep extends Car{
	void carname() {
		System.out.println("Grand Chirokee");
	}
}