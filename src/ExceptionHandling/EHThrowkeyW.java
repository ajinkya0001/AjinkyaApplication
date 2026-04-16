package ExceptionHandling;

import java.util.Scanner;

public class EHThrowkeyW {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main Started");
		try {
			Demo1 d = new Demo1();
			d.fun1();
		}
		catch(Exception e){
			System.out.println("Exception handled in Main");
		}
		System.out.println("Main executed");
	}

}
class Demo1{
	
	void fun1() throws Exception{
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("fun1 Started");
			System.out.println("Enter a : ");
			int a = sc.nextInt();
			System.out.println("Enter b : ");
			int b = sc.nextInt();
			
			int c = a/b;
			System.out.println(c);
		}
		catch(ArithmeticException e) {
			System.out.println("Exception Get handled");
			throw e;
		}
		finally {
			System.out.println("Fun1 Method get executed");
		}
	}
}


/* throw keyword
 * 
 * this is used to throwing an exception object it will used in catch block 
 * we can throw only one EXCEPTION AT A TIME BY USING THIS THROW KEYWORD
 * 
 * THE MAIN EXCEPTION IS OCCURRED IN fun1 method  IN FUN1 METHOD WWE USE THROW E
 * THIS WILL GET CARRY THAT EXCEPTION TO THE CALLER METHOD OF THAT FUN1 MEANS MAIN METHOD THEN AGAIN
 * IT TRY TO HANDLE IT THEN EXCEUTE THE THING REMAINING THEN PROGRAM STOPS THE EXECUTION
 * 
 * IF WE NOT USE THE THROW KEYWORD IT WILL NEVER GIVE U ERROR
 * BUT IT NOT EXECUTE THE CATCH BLOCK OF THE MAIN METHOD 
 * 
 * IF WE GUVE THROW E IN FUN1 AND WE CANNOT HANDLE IN THE MAIN METHOD THEN IT WILL CAUSE THE UNWANTED
 * OR ABNORMAL TERMINATION OF PROGRAM 
 * 
 * IF WE USE THE THROW KEYWORD THEN WE NEED TO HANDLE IT IN THE CALLER METHOD ITSELF 
 * 
 * 
 * THROWS : : : : : 
 * IT INDICATES THE MULTIPLE EXCEPTION ARE PRESENTS IN THE SET OF CODE
 * 
 * THROWS HANDLE THE MULTIPLE EXCEPTIONS AT TIME 
 * 
 * if we use throws keyword with one method we again need to handle it compulsory
 * inside the caller method 
 * thats why we use throws 
 * 
 * 
 * */
 