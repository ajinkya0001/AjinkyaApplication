package Revise;

public class ConstructorChaining {
	public static void main(String[] args) {
		Child c = new Child();
		
		c.setName("Ajinkya");
		c.setAge(23);
		System.out.println(c.getName());
		System.out.println(c.getAge());
	}
}



class Child{
	private String name;
	private int age;
	public void setName(String name) {
		this.name = name;
	}
	
	public void setAge(int ag) {
		if(ag>0) {
			this.age = ag;
		}else {
			System.out.println("Not Valid age");
		}
	}
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
}