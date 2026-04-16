package Collection.list;

import java.util.ArrayList;

public class list {

	public static void main(String[] args) { 
		ArrayList a =  new ArrayList(); //  we created one heterogeneous or homogeneous array lis 
		  
		a.add(10);     //  method to add elements in java multiple 
		a.add("Stein");
		a.add(true);
		a.add("HEllo");
		a.add("Hie");
		a.add(null);
		a.add(1, "LLL");
		
		System.out.println(a);
		
		
		ArrayList a1 =  new ArrayList();
		
		a1.add("Ajinkya");
		a1.add("Sidddiii");
		a1.add("Tejaaaaa");
		a1.add("Rushimaneeeee");
		
		
		a.addAll(a1);    /// add one another arraylist inside it 
		System.out.println(a);
		
		a.remove(3);   //  remove by index 
		System.out.println(a);
		
		System.out.println(a.size());  //  get the size of the array 
		
		System.out.println(a.isEmpty()); //  to check whether it is empty or not 
		
		System.out.println(a.contains("Ajinkya"));     //  checking constains or not
		
		a.clear();
		System.out.println(a);
		
	}

}
