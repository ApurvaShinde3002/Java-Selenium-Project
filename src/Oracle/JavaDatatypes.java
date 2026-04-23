package Oracle;

public class JavaDatatypes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int myNum =5;
	System.out.println(myNum); // Integer (whole number) 
	float myfloatNum = 5.99f;// Floating point number
	System.out.println(myfloatNum);
	char myletter = 'D';  // Character
	System.out.println(myletter);
	boolean mybool = true;   // Boolean
	System.out.println(mybool);
	String mytext = "Hello";  // String
	System.out.println(mytext);
	
	//You Cannot Change the Type
	
	int myNum1= 5;       // myNum is an int
	System.out.println(myNum1);
	// myNum = "Hello";  // Error: cannot assign a String to an int

	String myText = "Hi"; // myText is a String
	// myText = 123;      // Error: cannot assign a number to a String
	System.out.println(myText);
	
	//Integer types
	//byte The byte data type can store whole numbers from -128 to 127
	byte myNum2 = 100;
	System.out.println(myNum2);
	
	//short The short data type can store whole numbers from -32768 to 32767:
	short myNum3 = 5000;
	System.out.println(myNum3);
	
	//int The int data type can store whole numbers from -2147483648 to 2147483647. 

	int myNum4 = 100000;
	System.out.println(myNum4);
	// Long The long data type can store whole numbers from -9223372036854775808 to 9223372036854775807.
	
	long myNum5 = 1500000000L;
	System.out.println(myNum5);
	
	// floating point types floating point type whenever you need a number with a decimal, such as 9.99 or 3.14515.
	
	float myNum6 = 5.75f;
	System.out.println(myNum6);
	
	//The float and double data types can store fractional numbers.
	double myNum7 = 19.99d;
	System.out.println(myNum7);
	
	float f1 = 35e3f;
	double d1 = 12E4d;
	System.out.println(f1);
	System.out.println(d1);
	// boolean datatypes
	boolean isJavaFun = true;
	boolean isFishTasty = false;
	System.out.println(isJavaFun);     // Outputs true
	System.out.println(isFishTasty);   // Outputs false
	// char 
	char myGrade = 'B';
	System.out.println(myGrade); 
	
	char myVar1 = 65, myVar2 = 66, myVar3 = 67;
	System.out.println(myVar1);
	System.out.println(myVar2);
	System.out.println(myVar3);
	
	// String 
	String greeting = "Hello World";
	System.out.println(greeting);
	
	// create variables of different data types
	int items = 50;
	float costPeritem = 9.99f;
	float totalcost = items * costPeritem;
	char currency = '$';
	// Print variables
	System.out.println("Number of items: " + items);
	System.out.println("Cost per item: " + costPeritem + currency);
	System.out.println("Total cost = " + totalcost + currency);
	// var
	var x = 5;
	System.out.println(x);
	var myNum8 = 5;         // int
	System.out.println(myNum8);
	var myDouble = 9.98;   // double
	System.out.println(myDouble);
	var myChar = 'D';      // char
	System.out.println(myChar);
	var myBoolean = true;  // boolean
	System.out.println(myBoolean);
	var myString = "Hello"; // String
	System.out.println(myString);
	
//	var x; // Error
	var x1 = 5;  // OK
	System.out.println( x1);
	
	var x2 = 5;
	System.out.println( x2);
	//x3 = 10;
	//System.out.println( x3);
//	x4 = 9.99;
	//System.out.println( x4);
	
	
	
	
	
	
	
	
	
	
	}

}
