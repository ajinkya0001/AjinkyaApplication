package Collection.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LLWithFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		
		ArrayList<Teacher2> a = new ArrayList<Teacher2>();             //a is a list that can store objects of type Teacher2.
//		LinkedList<Teacher2> a = new LinkedList<Teacher2>();
		
		Teacher2 t = new Teacher2("Monisha", "Math-1", 90000);         //Each object stores → Name, Subject, Salary.
		Teacher2 t1 = new Teacher2("sakshii", "Math-1", 9800);
		Teacher2 t2 = new Teacher2("Sameee", "CHem", 9800);
		Teacher2 t3 = new Teacher2("Damee", "Phy", 9800);
		Teacher2 t4 = new Teacher2("Nitiii", "Cloud", 9800);
		Teacher2 t5 = new Teacher2("saidh", "Science", 9800);
		
		a.addAll(Arrays.asList(t,t1,t2,t3,t4,t5));              // This adds all teachers into the ArrayList a.
		
		
		File f = new File("D:\\NewJava\\FileFolder\\LinkedlistData.txt");
		
		f.createNewFile();
		
		FileWriter fw =  new FileWriter(f);    //FileWriter is used to write data into the file.
		
		for(Teacher2 te : a) {
			fw.write(te.toString() + "\n");     //      If you directly write fw.write(te + "\n");, Java doesn’t know how to convert the object into a string.
													//By default, every object has a toString() method (inherited from Object class), but it just prints address of every obj of Teachr2 
		}
		
		fw.flush();                     // fw.flush() ensures all data is written.
		
		System.out.println("File Created Successfully and write inside file is also done!!");
		
		FileReader fr = new FileReader(f);
		BufferedReader br = new BufferedReader(fr);               //BufferedReader helps to read line by line.
		
		String s = null;
		while((s=br.readLine())!=null) {
			System.out.println(s);
		}
	}

}

/* BufferedReader ::   provides the handy method readLine(), which reads a whole line at once instead of single characters. 
 *  BufferedReader adds a buffer (temporary memory) so it can read data more efficiently. */


class Teacher2{
	String name;
	String sub;
	double sal;
	public Teacher2(String nm, String sub, double s) {
		this.name = nm;
		this.sub =  sub;
		this.sal = s;
	}
	
	@Override
	public String toString() {
		return name + " " + sub + " " + sal;
	}
}