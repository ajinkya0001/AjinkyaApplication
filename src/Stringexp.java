
public class Stringexp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s = "hello";
		String s1 = " world";
//		String s3 = s + s1;
		String s3 = s.concat(s1);
		
		
		String s4 = "hello world";
		System.out.println(s3);
		System.out.println(s4);
		
		
		if(s3==s4) {
			System.out.println(true);
		}else {
			System.out.println(false);   //  not same bcoz the cancatination will be at the time of run  time and 
			// then it will get stored inside the non constant pool
		}
	}

}



// string buffer will  store the values inside the char array 
