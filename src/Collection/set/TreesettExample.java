package Collection.set;

import java.util.TreeSet;

public class TreesettExample {

	public static void main(String[] args) {
		
		TreeSet<Integer> ts = new TreeSet<Integer>();
		ts.add(45);
		ts.add(89);
		ts.add(89); //  if u enter the duplicate data then it will get only one valur
		ts.add(89);
		ts.add(896);
		ts.add(96);
		ts.add(69);
		System.out.println(ts);
		
		TreeSet<String> ts1 = new TreeSet<String>();
		ts1.add("ab");
		ts1.add("aa");
		ts1.add("aa");
		ts1.add("ac");
		System.out.println(ts1);
	}

}
