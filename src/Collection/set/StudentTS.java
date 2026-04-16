package Collection.set;

import java.util.TreeSet;

public class StudentTS implements Comparable<StudentTS> {

	String name;
	int age;
	StudentTS(String nm, int age){
		this.name = nm;
		this.age = age;
	}
	
	@Override
//	public int compareTo(StudentTS o) {
//		return this.age - o.age;        //  ascending age
//	}
	
//	public int compareTo(StudentTS o) {
//		return this.name.compareTo(o.name);     // ascending name
//	}
//	public int compareTo(StudentTS o) {
//		return   o.age - this.age;          //  decsending age 
//	}
	
	public int compareTo(StudentTS o) {
		return  o.name.compareTo(this.name);
	}
	
	@Override
	public String toString() {
		return name + " " + age;
	}
	
	public static void main(String[] args) {
		
		TreeSet<StudentTS> st = new TreeSet<StudentTS>();
		st.add(new StudentTS("Ravi", 23));
		st.add(new StudentTS("Alffi", 89));
		st.add(new StudentTS("Bitti", 52));
		st.add(new StudentTS("Shweta", 39));
		st.add(new StudentTS("Sakshi", 39));
		System.out.println(st);
	}
	

}
