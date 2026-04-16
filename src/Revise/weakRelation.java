package Revise;

public class weakRelation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Engine e = new Engine();
		e.start();
		
		Car c = new Car();
		c.drive(e);
	}

}


class Car{
	void drive(Engine e) {
		e.start();
		System.out.println("Car is driving");
	}
}

class Engine{
	void start() {
		System.out.println("Engine start");
	}
	
}