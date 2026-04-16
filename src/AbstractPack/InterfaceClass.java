package AbstractPack;

public class InterfaceClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Remote r1 = new TV();
		r1.turnOn();
		r1.turnOff();
		r1.incVol();
		r1.decVol();
		
		TV r2 = new TV();
		r2.turnOn();
		r2.turnOff();
		r2.incVol();
		r2.decVol();
	}

}

interface Remote{
	public abstract void turnOn();
	
	void turnOff();
	
	void incVol();
	
	void decVol();
	
	// here we need to give only abstract methods 
	// it is mandatory to give public abstract her
	// in case we not give this then by default inside interface it assume that thing
	// hence every method in interface is abstract only
}

class TV implements Remote{
	@Override
	public void turnOn() {
		System.out.println("Turn On TV");
	}
	
	public void turnOff() {
		System.out.println("Turn Off the TV");
	}
	public void incVol() {
		System.out.println("Increase the volume");
	}
	
	public void decVol() {
		System.out.println("decrease the volume");
	}
}


/*				INTERFACE
 * 
 * INTERFACE : INTERMEDIATE BETWEEN SERVICE PROVIDER AND CONSUMER
 * 
 * INTERFACE COLLECTION OF ABSTRACT METHOD 
 * EVERY METHOD SHOULD BE AN ABSTRACT METHOD AND THAT METHOD IS HAVING PUBLIC ACCESS MOD
 * 
 * AFTER OVERRIDING THAT MTHOD IN SUB CLASS WE NEED TO INCREASE ITS VISIBILITY HENCE WE GIVE IT THE PUBLIC
 * 
 * NOT POSSIBLE TO CREATE AN OBJECT BUT POSSIBLE TO CREATE AN REFERENCE OF IT
 * 
 * BY USING INTERFACE [IMPLEMENTS] WE CAN ACHIVE THE 100% ABSTRACTION AND ALSO WE ACHIVE THE MULTIPLE INHERITANCE 
 * 
 * INRTERFACE DOES NOT CONTAIN ANY CONSTRUCTOR OR BLOCKS OR CONCRETE METHODS IT ONLY CONSISTS THE ABSTRACT METHOD
 * 
 * 
 * 
 * 
 * 
 * */
 