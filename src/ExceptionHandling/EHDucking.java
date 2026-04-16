package ExceptionHandling;

import java.util.Scanner;

public class EHDucking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main Started");
		try {
			Demo2 d2 = new Demo2();
			d2.fun1();
		}
		catch(Exception e) {
			System.out.println("Exception handled in main ");
			e.printStackTrace();
			System.err.println(e.getMessage());
			
		}
		System.out.println("main executed");
	}

}
class Demo2{
	
	void fun1() throws Exception{
		Scanner sc = new Scanner(System.in);
			System.out.println("fun1 Started");
			System.out.println("Enter a : ");
			int a = sc.nextInt();
			System.out.println("Enter b : ");
			int b = sc.nextInt();
			
			int c = a/b;
			System.out.println(c);
			System.out.println("fun1 Executed");
	}
}