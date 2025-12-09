package javaIoStream;

import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {
	
	  public static void main(String[] args) {
	        try {
	            FileWriter fw = new FileWriter("C:\\Users\\2323951\\OneDrive - TCS COM PROD\\Desktop\\Java_Training\\Demo\\src\\javaIoStream\\Demo1"); // creates file if not exists
	            fw.write("Hello, this is a sample text written using File IO.\n");
	            fw.write("Java FileWriter makes writing to files easy.");
	            fw.write("main hoon Don.");
	            fw.close(); // close the stream
	            System.out.println("Data written to file successfully!");
	        } 
	        catch (IOException e) {
	            System.out.println("Error occurred: " + e.getMessage());
	        }
	    }
	
}
