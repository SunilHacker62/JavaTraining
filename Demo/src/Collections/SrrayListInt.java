package Collections;

import java.util.ArrayList;

public class SrrayListInt {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> a = new ArrayList<>();
		a.add(2);
		a.add(4);
		a.add(6);
		a.add(8);
		System.out.println("Added Numbers :"+" "+a);
		a.set(2, 60);
		System.out.println("Setted Number :"+" "+a);
		a.remove(1);
		System.out.println("After Removing :"+" "+a);
		
	}
}
