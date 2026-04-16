package ExceptionHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class EHwithFile {
	public static void main(String[] args) {
		int a = 65;
		File f = new File("D:\\EclipseJavaWorkspace\\JavaWorkspace1\\AjinkyaApplication\\bin\\ExceptionHandling\\newDemotextfile");
		FileWriter fw = null;
		try {
			f.createNewFile();
			System.out.println("File Created");
			fw = new FileWriter(f, true);            // here we use this true bcoz we can store the previously written data no need to write multiple this will used to store the previous data
//			fw.write("Hello Every One\n");
//			fw.write(a);    // this print A ascii value of a is 65 hence 
			
			fw.write("\n" + a);     //  if we print like this then it prints the a as integer double conversion happens
			System.out.println("Witten inside File");
			fw.flush();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		finally {
			try {
				fw.close();
				System.out.println("Costly Resource Closed");
			}
			catch (IOException e) {
				e.getMessage();
			}
		}
	}
}
