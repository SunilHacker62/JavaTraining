package Collections;

import java.util.ArrayList;

public class ArrayLiist {
	
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		
		//Add the value
		list.add("apple");
		list.add("banana");
		System.out.println(list);
		
		//Update the value
		list.set(0, "mango");
		System.out.println(list);
		
		//Delete the value
		list.remove(1);
		System.out.println(list);
				 
	}

}
