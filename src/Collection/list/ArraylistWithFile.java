package Collection.list;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ArraylistWithFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		ArrayList<String> ar = new ArrayList<String>();         // here we create one array list inside that we are putting the string data
		
		ar.add("Priyankaaa");
		ar.add("Monishaaa");
		ar.add("Sakshii");
		ar.add("Rashmithaaa");      // adding data to the array list
		
		
		
		System.out.println(ar);
		
		File f = new File("D:\\NewJava\\FileFolder\\StudentData.txt");    // we created on file 
		f.createNewFile();
		System.out.println("File get Created");
		
		FileWriter fw =  new FileWriter(f, true);   //  we create on fileWriter object inside that we pass the file ref and "true" for we need to save the previous data 
		
		for(String s : ar) {      // for each loop here we are writing/ adding  that element to the file 
			fw.write(s + "\n");        //  writing elements to file 
		}
		fw.flush();    //  explain below 
		System.out.println("Data added successfuly");
		
		
		FileReader fr = new FileReader(f);    // file readre Object 
		
		BufferedReader br =  new BufferedReader(fr);
		String s = null;
		while((s=br.readLine())!=null) {
			System.out.println(s);
		}
		
	}

}



//Without flush(): Your data might remain in memory and not yet appear in the file until the buffer is full or you close the stream.
//
//With flush(): You ensure that everything written so far is pushed into the file right away.
