package javaIoStream;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFromFile {
	
	 public static void main(String[] args) {
	        try {
	            BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\2323951\\OneDrive - TCS COM PROD\\Desktop\\Java_Training\\Demo\\src\\javaIoStream\\Demo1")); // creates file if not exists"));
	            String line;

	            System.out.println("---- File Content ----");
	            while ((line = br.readLine()) != null) {
	                System.out.println(line);
	            }

	            br.close();
	        } 
	        catch (IOException e) {
	            System.out.println("Error occurred: " + e.getMessage());
	        }
	    }

}
