package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EH2multipleCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a[] = new int[100];
		
		System.out.println("Enter a : ");
		int b = sc.nextInt();
		
		System.out.println("Enter a : ");
		int c = sc.nextInt();
		
		int d;
		try {
			d = b/c;
			System.out.println("Answer : " +d);
			System.out.print("Enter index : ");
			System.out.println(a[sc.nextInt()]);
		}
//		catch(Exception e) {       //  this will be here not possible 
//			System.out.println("Universal exception Handler : BAAP");    
//		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Entered num is More than size of array Enter valid no between range : " + e);
			System.out.print("Again Enter");
			System.out.println(a[sc.nextInt()]);
		}
		catch(InputMismatchException e) {
			System.out.println("U no enter the datof type int Enter the number not a String : " + e);
			sc.nextLine();         //  this will needed for there is one bug in java its not handled thats why 
			System.out.println(a[sc.nextInt()]);
		}
		catch(ArithmeticException e) {
			System.out.println("Enter the b value more than 0 not zero : ");
			c = sc.nextInt();
			d = b/c;
			System.out.println("Answer : " + d);
		}
		catch(Exception e) {
			System.out.println("Universal exception Handler : BAAP");
		}
	}

}
