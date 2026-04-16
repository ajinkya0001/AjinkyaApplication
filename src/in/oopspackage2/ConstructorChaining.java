package in.oopspackage2;

public class ConstructorChaining {
	String breed;
	float height;
	Dog d;
	public ConstructorChaining(String breed) {
		// TODO Auto-generated constructor stub
		this.breed = breed;
	}
	public ConstructorChaining(String breed, float height) {
		// TODO Auto-generated constructor stub
		this(breed);
		this.height = height;
	}
	public ConstructorChaining(String breed, float height, Dog d) {
		// TODO Auto-generated constructor stub
		this(breed, height);
		this.d = d;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ConstructorChaining aminal1 = new ConstructorChaining("Jerman Shepherd", 3.0f, new Dog());
		System.out.println(aminal1.breed + " " + aminal1.height + " " + aminal1.d);
	}

}
class Dog{
	int legs = 4;
}