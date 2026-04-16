package in.oopspackage2;

public class PartiallyEncaps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student1 s1 = new Student1("Ajinkya", 87);
		System.out.println(s1.getName());
		System.out.println(s1.getMarks());
	}

}
class Student1{
	private String name;
	private int marks;
	Student1(String nm, int marks){       // paritally encapsulated 
		this.name = nm;
		if(marks>0) {
			this.marks = marks;
		}
	}
	public String getName() {
		return name;
	}
	public int getMarks() {
		return marks;
	}
}

// PArtially encapsulated means to having constructor to initialize the variables not using setter only getter is used to access the variabkes