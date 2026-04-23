package Oracle;

public class Variable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	// String example
		String name = "John";
	System.out.println(name);
	
	// myNum
	
	int myNum = 15;
	System.out.println(myNum);
	// variable without assigning
	int myNum1;
	myNum1 = 15;
	System.out.println(myNum1);
	
	int myNum2 = 15;
	myNum2 = 20;// myNum is now 20
	System.out.println(myNum2);
	
	final int myNum3 = 15;
	//myNum3 =20; // will generate an error: cannot assign a value to a final variable
	System.out.println(myNum3);
	
	int myNum4 = 5;
	System.out.println(myNum4);
	float myFloatNum = 5.99f;
	System.out.println(myFloatNum);
	char myLetter = 'D';
	System.out.println(myLetter);
	boolean myBool = true;
	System.out.println(myBool);
	String myText = "Hello";
	System.out.println(myText);
	
	String name1 = "John";
	System.out.println("Hello " + name1);
	
	//Character + another  word in string
	String FirstName1 = "John";
	String LastName1 = "Doe";
	String FullName = FirstName1 + LastName1;
	System.out.println(FullName);
	
	int x = 5;
	int y = 6;
	System.out.println(x+y); // print the value of x+y
	
	//Mixing Text and Numbers
	int x1 = 5;
	int y1 = 6;

	System.out.println("The sum is " + x1 + y1);   // Prints: The sum is 56
	System.out.println("The sum is " + (x1 + y1)); // Prints: The sum is 11
	
	//Java Declare Multiple Variables
	int x2 = 5;
	int y2 = 6;
	int z = 50;
	System.out.println(x2+y2+z); // 61 
	
	int x3 = 5, y3 = 6, z1 = 50;
	System.out.println(x3+y3+z1);//61
	
	int x4, y4, z2;
	x4 = y4 = z2 = 50;
	System.out.println(x4 + y4 + z2); // 150


	final int MINUTES_PER_HOUR = 60;
	System.out.println( MINUTES_PER_HOUR ); // 150
	final int BIRTHYEAR = 1980;
	System.out.println(BIRTHYEAR ); // 150
	
	String studentName = "John Doe";
	int studentID = 15;
	int studentAge = 23;
	float studentfee = 75.25f;
	char studentGrade = 'B';
	
	// Print variables
	System.out.println("Student name: " + studentName);
	System.out.println("Student id: " + studentID);
	System.out.println("Student age: " + studentAge);
	System.out.println("Student fee: " + studentfee);
	System.out.println("Student grade: " + studentGrade);
	
	
	}

}
