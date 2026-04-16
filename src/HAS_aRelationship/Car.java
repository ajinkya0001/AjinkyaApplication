package HAS_aRelationship;

public class Car {
	String name;
	Engine e;
	Car(String nm, String type){
		this.name = nm;
		this.e = new Engine(type);
	}
}
