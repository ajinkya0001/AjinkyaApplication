package oopspackage;

public class Constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
		s1.display();
	}

}

class Student{
	String name;
	int id;
	public Student(){
		name = "Ajinkya";
		id = 100;
		System.out.println("Constructor Called");
	}
	void display() {
		System.out.println(name + "  " + id);
	}
}