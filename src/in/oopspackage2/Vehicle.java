package in.oopspackage2;

public class Vehicle {
	String company;
	String name;
	double price;
	Car c;
	Vehicle(String company){
		this.company = company;
	}
	Vehicle(String company, String name){
		this.company = company;
		this.name = name;
	}
	Vehicle(String company, String name, double price, Car c){
		this.company = company;
		this.name = name;
		this.price = price;
		this.c = c;
	}
	void display() {
		System.out.println("Vehicle Info : " + "\n Comapany Name : " + company + "\n Car Name : " + name + "\n Car Price : " + price + "cr \n Fuel Capacity : " + c);
	}
}
