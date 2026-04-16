package Revise;

public class hasastrongrel {
	public static void main(String[] args) {
		water w =  new water("Sea water", "shark");
		System.out.println(w.type);
		System.out.println(w.f);
	}
	
	

}


class water{
	String type;
	Fish f;
	water(String t, String f){
		this.type = t;
		this.f = new Fish(f);
	}
}

class Fish{
	String name;
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return " " + name;
	}
	
	Fish(String n){
		this.name = n;
	}
}