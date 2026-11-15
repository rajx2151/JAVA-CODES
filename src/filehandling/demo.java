package filehandling;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class demo {
	
	void Createfile() throws IOException {
		FileWriter fw =new FileWriter("C:\\Users\\samad\\Desktop\\test.txt",true);
		try {
			System.out.println("File Created Succesfully");
		}catch(Exception e) {
		   System.out.println("Error");
		}
		fw.write("Hello Filehandling");
		fw.close();
	}

	public static void main (String args[]) {
		
	//	System.out.println();
		demo d =new demo ();
		try {
			d.Createfile();
		}catch(IOException z) {
			
			 z.printStackTrace();
		}
	
		
	}
}
		
	

