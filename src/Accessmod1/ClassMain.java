package Accessmod1;

public class ClassMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bb b1 = new Bb();
		Aa a1 = new Aa();    // this also working 
		
		a1.m1();     // 0 0 0 0 
		b1.m1();         // Accessmod1.Aa@5ca881b5  0 0 
	}

}
