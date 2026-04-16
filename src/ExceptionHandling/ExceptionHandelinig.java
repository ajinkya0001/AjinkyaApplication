package ExceptionHandling;
import java.util.Scanner;

public class ExceptionHandelinig {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int a= sc.nextInt();
		int b = sc.nextInt();
		
		try {
			int c = a/b;
			System.out.println(c);
			System.out.println("Hello");
		}
		catch(Exception e){
			b = 2;
			int c = a/b;
			System.out.println(c);
		};
	}

}
