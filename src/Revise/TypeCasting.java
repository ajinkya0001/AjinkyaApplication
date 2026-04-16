package Revise;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		byte a = 90;
		int a1 = a;         // im
		System.out.println(a + " " + a);
		
		
		short b =  45;
		int b1 = b; //im
		System.out.println(b + " " + b1);
		
		byte c = 70;
		short c1 = c;     // in
		System.out.println(c + " " + c1);
		
		short d = 90;     // expl
		byte d1 = (byte)d;
		System.out.println(d + " " + d1);
		
		byte e = 90;
		char e1 = (char)e;      // ex
		System.out.println(e + " " + e1);
		
		char f = 'S';
		byte f1 = (byte)f;    // ex
		System.out.println(f + " " + f1);
		
		char g = 'S';           // im
		int g1 = g;
		System.out.println(g + " " + g1);
		
		int h = 98;
		char h1 = (char)h;      //  ex
		System.out.println(h + " " + h1);
		
		long i = 78;
		int i1 = (int)i;           // ex 
		System.out.println(i + " "+ i1);
		
		int j = 87;
		long j1 = j; // im
		System.out.println(j + " " + j1);
		
		int k = 87;     // im
		float k1 = j;
		System.out.println(k + " " + k1);
		
		float l = 78.6f;
		int l1 = (int)l;
		System.out.println(l+ " "+ l1);        // ex
		
		float m = 45.6f;
		long m1 = (long)m;  // ex
		System.out.println(m + " "+ m1);
		
		long n = 45;
		float n1 = n;          // im
		System.out.println(n + " "+ n1);
		
		int o = 45;
		double o1 = o; // im
		System.out.println(o + " "+ o1);
		

		double p = 45;
		int p1 = (int)p; // ex
		System.out.println(p + " "+ p1);
		

		long q = 456;      // im
		double q1 = q;
		System.out.println(q + " "+ q1);
		

		double r = 89.56;     // ex
		long r1 = (long)r;
		System.out.println(r + " "+ r1);
		

		float s = 45;     // im
		double s1 = s;
		System.out.println(s + " "+ s1);
		
		double t = 45.96;    // ex
		float t1 = (float)t;
		System.out.println(t + " " + t1);
		
		

		short u = 45;
		char u1 = (char)u;       // ex 
		System.out.println(u + " "+ u1);
		

		char v = 'A';
		short v1 = (short)v;
		System.out.println(v +  " "  + v1);
		
		char w = 'A';
		float w1 = w;
		System.out.println(w+ " " + w1);
		
		
	}

}
