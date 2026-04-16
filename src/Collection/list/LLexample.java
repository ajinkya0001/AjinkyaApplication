package Collection.list;

import java.util.LinkedList;

public class LLexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedList l1 = new LinkedList();
		
		
		l1.add(10);
		l1.add(20);
		l1.add("Hiee");
		l1.add(true);
		l1.add("Apple");
		l1.add("Banana");
		l1.add("Dragon Fruit");
		
		System.out.println(l1);
		
		LinkedList<Integer> l2 = new LinkedList<Integer>();
		
		l2.add(45);
		l2.add(48);
		l2.add(46);
		l2.add(null);    //  it allows null values
		l2.add(45);    //  LL allows duplicate elements to add
		l2.add(45);
		l2.add(49);
		System.out.println(l2);
		
//		l1.addAll(l2);
		System.out.println(l1);
		
		l1.addFirst(l2);
		l1.addLast(78);
		System.out.println(l1.getFirst());
//		System.out.println(l1.getLast());
//		System.out.println(l1.removeFirst());
//		System.out.println(l1.removeFirstOccurrence(l2));
		
		System.out.println(l1);
		
		
		
	}

}
