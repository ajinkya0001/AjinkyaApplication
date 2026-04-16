package oopspackage;

public class MethodOverring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son1 s1 = new Son1();
		s1.drinks();
		Father1 f1 = new Father1();
		f1.drinks();
	}
}

class Father1{
//	 private void drinks() {     // this will be not visible to Son1 class bcoz private method cannot be inherited by  sub classes thats why it is not override
//	 void drinks() {             // this having the Default acc mod type hence it can be override
//   protected void drinks() {     // protected will get override
//	public void drinks() {       // it is also work
	void drinks() {
		System.out.println("Father Drinks Oakamith");
	}
}
class Son1 extends Father1{
	@Override                       // it is used to inform the compiler But it is option [@Override]
	//void drinks() {            // if in super class of this the method acc mod is default then it will work like default also or increase the visibility like protected or public
	//	protected void drinks() {                // here protected or public not working with default or private 
	public void drinks() {                 // only public will allow if Super class is having public acc mod of this method
		System.out.println("Son Drinks Milk");
	}
}