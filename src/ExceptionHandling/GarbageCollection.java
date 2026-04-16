package ExceptionHandling;

public class GarbageCollection {
	
	protected void finalize() throws Throwable{
		System.out.println(this + "Obj is deleted");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo11 d1 = new Demo11();
		Demo11 d2 = new Demo11();
		System.out.println(d1);
		System.out.println(d2);
		
		d1 = d2;
		System.out.println(d1 + " " + d2);
		d1 = null; d2 = null;
		System.gc();
		
		System.out.println(d1 + " " + d2);
	}

}


class Demo11{
	
}
//class Demo12{
//	
//}