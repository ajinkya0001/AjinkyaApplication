package Collection.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.ListIterator;

public class ListIteratorExample {

	public static void main(String[] args) {
		
		LinkedList<Teacher> l = new LinkedList<Teacher>();
		l.add(new Teacher("Ajinkya","Science", 5000));
		l.add(new Teacher("Priyanka","Chem", 56010));
		l.add(new Teacher("Ravi","Phyyy",80420));
		l.add(new Teacher("Abhiiii","Marathi", 57800));
		
		Teacher t = new Teacher("Monisha", "ABC", 90000);
		Teacher t1 = new Teacher("sakshii", "dad", 9800);
		
		l.addAll(Arrays.asList(t,t1));
		
		System.out.println(l);
		System.out.println();
		System.out.println("Iterator Through For loop : ");
		for(int i=0; i<l.size(); i++) {
			System.out.println(l.get(i));
		}
		System.out.println();
		
		
		System.out.println("Iterator Through For loop : ");
		 for (Teacher tea : l) {
		      System.out.println(tea);
		 }
		 
		 System.out.println();
		 System.out.println("Iterrator through iterator");
		 
		 ListIterator<Teacher> itr = l.listIterator();
		 
		 while(itr.hasNext()) {
			 System.out.println(itr.next());
		 }
		 
		 System.out.println();
		 System.out.println("printing in reverse");
		  while(itr.hasPrevious()) {
		      System.out.println(itr.previous());
		  }
	}

}

class Teacher{
	String name;
	String sub;
	double sal;
	public Teacher(String nm, String sub, double s) {
		this.name = nm;
		this.sub =  sub;
		this.sal = s;
	}
	
	@Override
	public String toString() {
		return name + " " + sub + " " + sal;    //  toString() method → returns teacher info as a string → "Name Subject Salary".
	}
}