package javaIoStream;

import java.io.FileInputStream;
import java.io.IOException;

public class FileIpStream {
	
	 public static void main(String[] args) {
	        try {
	            FileInputStream fi = new FileInputStream("C:\\Users\\2323951\\OneDrive - TCS COM PROD\\Desktop\\Java_Training\\Demo\\src\\javaIoStream\\Demo1");
	            
	            int ch;
	            while((ch=fi.read())!=-1) {
	            	if(ch!='\n' && ch != '\r') {
	            	System.out.println((char)ch);
	            	}
	            }
	            fi.close();
	        } 
	        catch (IOException e) {
	            System.out.println("Error occurred: " + e.getMessage());
	        }

	 }
}
