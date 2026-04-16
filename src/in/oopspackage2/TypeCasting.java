package in.oopspackage2;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// short to int 
		short a = 10;
		int b = a;
		System.out.println(a + " " + b);   // done
		
		// int to short
		int c = 10;
		short d = (short)c;               // inplicit not possible need to do with explicit
		System.out.println(c + " " + d);
		
		// byte to int and int to byte
		byte e = 90;
		int f = e;
		System.out.println(e + " " + f);    // implicit done
		
		int g = 90;
//		byte h = g;                        // implicit not possible do explicit 
		byte h = (byte)g;
		System.out.println(g + " " + h);
		
		// int to float float to int
		int i = 41;
		float j = i;
		System.out.println(i + " " + j);
		
		float k = 41.56f;
//		int l = k;       // implicit not possibl 
		int l = (int)k;        // explicit possible
		System.out.println(k + " " + l);
		
		// float to double double to float
		float m = 156.25f;
		double n = m;
		System.out.println(m + " " + n);
		
		double o = 56.32;
		float p  = (float)o;
		System.out.println(o + " " + p);
		
		// int to double double to int 
		int q = 45;
		double r = q;
		System.out.println(q + " " + r);
		
		double s = 25.36;
		int t = (int)s;
		System.out.println(s + " " + t);
		
		// char to int and int to char
		
		char u = 'A';
		int v = u;             // implicit possible
		System.out.println(u + " " + v);
		
		int w = 112;
		char x = (char)w;
		System.out.println(w + " " + x);
		
		// char to byte and byte to char
		
		char y = 'R';                   ///  this both will be possible with explicit only not implicitly 
		byte z = (byte)y;
		System.out.println(y + " " + z);
		
		byte as = 23;
		char ab = (char)as;
		System.out.println(as + " " + ab);
		
		//  except 
	}

}
