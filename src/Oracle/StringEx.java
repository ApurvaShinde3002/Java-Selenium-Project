package Oracle;

public class StringEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		String greeting = "Hello";
		
		String txt = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		System.out.println("The length of the txt string is: " + txt.length());
		
		String txt1 = "Hello World";
		System.out.println(txt1.toUpperCase());   // Outputs "HELLO WORLD"
		System.out.println(txt1.toLowerCase());   // Outputs "hello world"
		
		
		String txt2 = "Please locate where 'locate' occurs!";
		System.out.println(txt2.indexOf("locate")); // Outputs 7
		
		
		String txt3 = "Hello";
		System.out.println(txt3.charAt(0));  // H
		System.out.println(txt3.charAt(4));  // o
		
		//Comparing Strings
		
		String txter = "Hello";
		String txtty = "Hello";

		String txtui = "Greetings";
		String txtop = "Great things";

		System.out.println(txter.equals(txtty));  // true
		System.out.println(txtui.equals(txtop));  // false
		
		//Removing Whitespace
		
		String txtvv = "   Hello World   ";
		System.out.println("Before: [" + txtvv + "]");
		System.out.println("After:  [" + txtvv.trim() + "]");
		
		//String Concatenation
		
		String firstName = "John";
		String lastName = "Doe";
		System.out.println(firstName + " " + lastName);
		
		
		String name = "John";
		int age = 25;
		System.out.println("My name is " + name + " and I am " + age + " years old.");
		
		//The concat() Method
		
		String firstName1 = "John ";
		String lastName1 = "Doe";
		System.out.println(firstName1.concat(lastName1));
		
		String a = "Java ";
		String b = "is ";
		String c = "fun!";
		String result = a.concat(b).concat(c);
		System.out.println(result);
		
		
		//java Numbers and Strings
		
		int x = 10;
		int y = 20;
		int z = x + y;  // z will be 30 (an integer/number)
		
		System.out.println(z);
		
		String x1 = "10";
		String y1 = "20";
		String z1 = x1 + y;  // z will be 1020 (a String)
		System.out.println(z1);
		
		
		
		
		
		
		
		
	}

}
