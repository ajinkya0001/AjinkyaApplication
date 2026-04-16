package ExceptionHandling;

import java.io.IOException;

public class EHuserDefinedExp {
	void VerifyAge(int age) throws InvalidUserException{
		if(age>=18) {
			System.out.println("Eligible for Driving");
		}else {
			InvalidUserException e = new InvalidUserException();
			throw e;
		}
	}
	public static void main(String[] args) throws IOException, InvalidUserException{
		// TODO Auto-generated method stub
		try {
			EHuserDefinedExp a = new EHuserDefinedExp();
			a.VerifyAge(15);
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
		}
		System.out.println("Main Executed");
	}

}



// user defined exception
class InvalidUserException extends Exception{
	@Override
	public String getMessage() {
		return "Invalid Age";
	}
	
}