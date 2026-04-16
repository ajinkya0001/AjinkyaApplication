package Revise;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FilePractice {

	public static void main(String[] args) throws IOException {
		ArrayList<String> al = new ArrayList<String>();
		al.add("Ajinkya");
		al.add("Tejas");
		al.add("Siddhant");
		al.add("Rushii");
		al.add("Aryan");
		al.add("Ajay");
		
		System.out.println(al);
		File f = new File("D:\\NewJava\\FileFolder\\DataStoreFile.txt");
		
		f.createNewFile();
		FileWriter fw = new FileWriter(f);
		for(String s:al) {
			fw.write(s + " \n");
		}
		fw.flush();
		System.out.println("Data Is Written inside fle");
		FileReader fr = new FileReader(f);
		BufferedReader br = new BufferedReader(fr);
		
	String s = null;
		while((s=br.readLine())!=null) {
			System.out.println(s);
		}
		
	}

}
