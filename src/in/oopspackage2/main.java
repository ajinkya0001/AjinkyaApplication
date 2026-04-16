package in.oopspackage2;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle v1 = new Vehicle("BMW");
		v1.display();
		
		Vehicle v2 = new Vehicle("BMW", "340i");
		v2.display();
		
		Vehicle v3 = new Vehicle("BMW", "X7 Luxury", 1.2,  new Car());
		v3.display();
		
		Vehicle v4 = new Vehicle("BMW", "X7 Luxury", 1.2,  new Car());
		v4.display();
		
		System.out.println();
		// for super
		
		Lokyyy l1 = new Lokyyy(50);
		System.out.println(l1.name + " " + l1.price);
		
	}

}
