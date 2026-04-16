package in.oopspackage2;

public class Mainclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Plane p = new Plane();
		CargoPlane cg = new CargoPlane();
		Jetplane jp = new Jetplane();
		Aircraft a = new Aircraft();
;		a.allowPlane(p);
		a.allowPlane(cg);
		a.allowPlane(jp);
	}

}

class Plane{
	void takeOff() {
		System.out.println("Plane takeOff");
	}
	void flying() {
		System.out.println("Plane takeOff");
	}
	void landing() {
		System.out.println("Plane takeOff");
	}
}

class CargoPlane extends Plane{
	@Override
	void takeOff() {
		System.out.println("CG takeOff");
	}
	@Override
	void flying() {
		System.out.println("CG flying");
	}
	@Override
	void landing() {
		System.out.println("CG landing");
	}
	
	void crash() {
		System.out.println("CG crash");
	}
}

class Jetplane extends Plane{
	@Override
	void takeOff() {
		System.out.println("Jet takeOff");
	}
	@Override
	void flying() {
		System.out.println("Jet flying");
	}
	@Override
	void landing() {
		System.out.println ("Jet landing");
	}
}

class Aircraft{
	void allowPlane(Plane ref) {
		ref.takeOff();
		ref.flying();
		ref.landing();
		if(ref instanceof CargoPlane) {          // down casting 
			((CargoPlane) ref).crash();
		}
	}
}


