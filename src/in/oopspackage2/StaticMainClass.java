package in.oopspackage2;

public class StaticMainClass {
	static int x,y;
	int a,b;
	
	static {
		System.out.println("SBS");
		System.out.println(x +" " + y);
		StaticMainClass s1 = new StaticMainClass();
		System.out.println(s1.a + " " + s1.b);
		System.out.println("SBExe");
	}
	{
		System.out.println("IBS");
		System.out.println(x +" " + y);
		System.out.println(a + " " + b);
		System.out.println("IBExe");
	}
	public StaticMainClass() {
		// TODO Auto-generated constructor stub
		System.out.println("CS");
		a = 10; b=20;
		x = 100; y = 200;
		System.out.println("CExe");
	}
	void m1() {
		System.out.println("M1 Start");
		System.out.println(x +" " + y);
//		StaticMainClass s1 = new StaticMainClass();
		System.out.println(a + " " + b);
		System.out.println("SBExe");
	}
	
	static void m2() {
		System.out.println("Static M2 start");
		System.out.println(x +" " + y);
		StaticMainClass s1 = new StaticMainClass();
		System.out.println(s1.a + " " + s1.b);
		System.out.println("static m2 Exe");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main Started");
//		System.out.println(a + " " b);
		StaticMainClass s2 = new StaticMainClass();
		System.out.println(x+ " " + y);
		System.out.println(s2.a+ " " + s2.b);
		s2.m1();
		StaticMainClass.m2();

		
	}

}
