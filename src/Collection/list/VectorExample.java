package Collection.list;

import java.util.Vector;

public class VectorExample {

	public static void main(String[] args) {

		Vector<Object> v = new Vector<>();  //  creation for hetrogeneous element store
		Vector<Integer> v2 = new Vector<Integer>();   //  creation of vector to store the particular integer datat type element
		
		v.add("Ajinkya");    //  add method 
		v.add("Apple");
		v.add(13);
		v.add(true);
		v.add(null);
		v.add("Redmi");
		v.add('S');
		
		
		System.out.println(v);
		
		v.add(5, "Sakshi");    // add at index 
		Vector<String> v1 = new Vector<String>();
		v1.add("Banana");     //  if we try to add some different ty pe element then it will throws an error like Type is not applicable 
		v1.add("Guava");
		
		v.addAll(v1);                //  for merging the data
		System.out.println(v);
		
		System.out.println(v.get(8));       //  get the element at particular index
		System.out.println(v.remove(5));       //  to remove the elements 
		System.out.println(v.set(5, 45));   // to replace the element from index and add new 
		System.out.println(v.size());      // size 
		System.out.println(v.isEmpty());     
		System.out.println(v.contains(54));
		v.clear();
		System.out.println(v);
	}

}


/*
 * VECTOR :-
 * 
 * its an array implementation of the list interface
 * it introduced in the JDK 1.0;
 * EXTENDS TO THE abstract List AND IMPLEMENTS THE LIST RANDOM ACCESS, CLONEABLE, SERIALIZABLE MARKER INTERFACES
 * 
 * IT USES THE DYNAMIC ARRAY DATA STRUCTURE TO STORE THE ELEMENTS 
 * IT ALLOWS THE USER TO ADD DUPLICATE ELEMENTS IN IT 
 * ALLOWS THE RANDOM ACCESS
 * 
 * 
 * IT IS SYNCHRONIZED : MEANS IT IS SAFE FOR THE THREAD SAFE OPERATIONS 
 * NOT SUITABLE FOR THE NON THREAD-SAFE OPERATIONS 
 * 
 * 
 * INITIAL CAPACITY  : 10
 * INCREMENTAL CAPACITY : NEWCAPACITY = OLDCAP * 2;
 * 
 * 
 * 
 * 
 * 
 * */
 