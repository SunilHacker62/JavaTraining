package practise;


public class Child extends Parent {
	
	public static void main(String[] args) {
		
		Child c = new Child();
		c.setName("sunil");
		c.setAge(28);
		String a = c.getName();
		int b = c.getAge();
		System.out.println("name is "+a+" "+"Age is "+b);
		
	}

}
