package in.oopspackage2;

public class WrapperClasses {

	public static void main(String[] args) {
		
		
		
		// 1 ] AUTOBOXING
		int a = 90;
		Integer a1 = a;
		System.out.println(a + " " + a1);
		
		long e = 4560;
		Long e1 = e;
		System.out.println(e + " " + e1);
		
		float g = 56.98f;
		Float g1 = g;
		System.out.println(g + "  " + g1);

		byte b = 8;
		Byte b1 = b;
		System.out.println(b + " " + b1);
		
		// cross type Autoboxing 
		
		
		short s = 5;
		Integer s1 = (int)s;
		System.out.println(s+" " + s1);
		
		int c = 4;
		Double c1 = (double)c;
		System.out.println(c + " "  +c1);
		
		byte d = 45;
		Double d1= (double)d;
		System.out.println(d + "  " + d1);
		
		
		
		long f = 536;
		Integer f1 =  (int)f;
		System.out.println(f + " " + f1);
		
		float h = 90.89f;
		Double h1 = (double)h;
		
		
		
		// premitive to non premitive 
		// int to String
		
		int i = 783;
		String i1 = Integer.toString(i);
		System.out.println(i + "  " + i1);            // int  to String  is by Integer.toString(i)
		
		byte j = 89;
		String j1 = Byte.toString(b);
		System.out.println(j + "  " + j1);
		
		long k = 78972161;
		String k1 = Long.toString(k);
		System.out.println(k + "  " + k1);
		
		
		
		/////////////////////////////////////////////////////////////////
		// UNBOXING 
		
//		Process of converting non primitive to primitive 
		
		
		Integer l = new Integer(12);
		int l1 = l;
		System.out.println(l + "  " + l1);
		
		
		Byte m = new Byte((byte)78);   //  we need to convert 
		byte m1 = m;
		System.out.println(m + "  " + m1);
		
		Short n = new Short((short)45);
		short n1 = n;
		System.out.println(n + "  " + n1);
		
		Short o = new Short((short)56);
		int o1 = o;
		System.out.println(o + "  "  + o1);
		
		
		Integer p = new Integer(12);
//		short p1 = p; not possible
		
		
		/////////////////////////////////////////////
		///
		// String to actual primitve data type 
		
		//String q = "ABCDS";       //  exception occurs : :: :: :: NumberFormatException
		String q = "100";
		int q1 = Integer.parseInt(q);
		System.out.println(q + "  " + q1);
		
//		String r = "A";
//		char r1 = Char.parseChar(r);     not possible 
		
		
		String t = "true";
		boolean t1 = Boolean.parseBoolean(t);
		System.out.println(t + "  " + t1);
		
	}

}



/* 	WRAPPER CLASSES 
 * 
 * Wrapper classes are the Inbuilt classes which willbe used to do typecast 
 * 
 * 1]  Premitive to non-premitive [Autobaxing]
 * 
 * 2] NonpreMitive to premitive [unboxing]
 * 
 * for every premitive data type it have its related wrapper class
 * 
 * byte --------> Byte
 * short --------> Short
 * int ----------> Integer
 * long ---------> Long
 * float ---------> Float
 * double --------> Double
 * char ----------> Char
 * boolean --------> Boolean
 * 
 * Wrapper classes are present in Java.lang package
 * 
 * Inside all the Wrapper class there is toString() and hashcode() methods are overridden 
 * 
 * 
 * 
 * 
 * */
 