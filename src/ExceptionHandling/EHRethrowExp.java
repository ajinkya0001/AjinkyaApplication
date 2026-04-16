package ExceptionHandling;

public class EHRethrowExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main Started");
		ExceptionRethrow ex = new ExceptionRethrow();
		ex.m();
		System.out.println("Main executed");
	}

}


class ExceptionRethrow{
	void m() {
		System.out.println("m method Started");
		try {
			m1();
		}
		catch(ArithmeticException | ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			System.err.println(e.getMessage());
//			e.getMessage();
		}
		
		System.out.println("M executed");
	}
	void m1() {
		System.out.println("M1 started");
		int c = 10/0;           /// from here it goes to the m() method after that it never get reverted to here 
		System.out.println(c);
		System.out.println("M1 Executed");
	}
}



// last 2 statements are not get executed then if we need to print that stt then we need to place that statements
//  inside the Finally statement