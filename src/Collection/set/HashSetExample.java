package Collection.set;

import java.util.Arrays;
import java.util.HashSet;

public class HashSetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<Integer> h = new HashSet<Integer>();
		h.addAll(Arrays.asList(452,16, 568, 85, 96, 89, 63));
		
		System.out.println(h);
	}

}
