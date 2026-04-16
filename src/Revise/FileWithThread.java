package Revise;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class FileWithThread implements Runnable {

	public static void main(String[] args) {
		
		FileWithThread f1 = new FileWithThread();
		
		Thread t = new Thread(f1);
		t.start();
		Thread t1 = new Thread(f1);
		t1.start();
		
	}

	@Override
	public void run() {
		try {
			insertDataFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	void insertDataFile() throws IOException {
		Student s = new Student("Ajinkya", 23);
		Student s1 = new Student("Aishaaa", 22);
		Student s2 = new Student("Sarthakkk", 23);
		
		ArrayList<Student> as = new ArrayList<Student>();
		
		as.addAll(Arrays.asList(s,s1,s2));
		
		
		File f = new File("D:\\NewJava\\FileFolder\\DataStoreFile.txt");
		f.createNewFile();
		FileWriter fw = new FileWriter(f, true);
		
		for(Student s4 : as) {
			fw.write(s4.toString() + " \n");
		}
		fw.flush();
		
		System.out.println("Writing inside file is Done!!");
		
	}

}


class Student{
	String name;
	int age;
	Student(String nm, int ag){
		this.name = nm;
		this.age = ag;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return name + " " + age;
	}
}