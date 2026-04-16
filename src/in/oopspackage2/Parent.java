package in.oopspackage2;

public class Parent {
	String name;
	Parent(String nm){         // user defined parameterized constructor this is
		name = nm;
		System.out.println("Parent Constructor with Para");
	}
	Parent(){
		this("Ajinkya");
		System.out.println("Parent constructor without para");
	}
}
