package in.oopspackage2;

public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
		s1.setName("Ajinkya");
//		s1.getName();
		s1.setAge(22);
//		s1.getAge();
		System.out.println(s1.getName());
		System.out.println(s1.getAge());
	}

}
class Student{
	private String name;
	private int age;
	public void setName(String nm) {
		name = nm;
	}
	public String getName() {
		return name;
	}
	public void setAge(int age) {
		if(age>0) {
			age = age;
		}else {
			System.out.println("Not valid");
		}
	}
	public int getAge(){
		return age;
	}
}


/* ENCAPSULATION : 
 *  PROCESS OF HINFING 
 * 
 */
 
