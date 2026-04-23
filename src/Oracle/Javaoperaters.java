package Oracle;

public class Javaoperaters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// Addition 	
	int x = 100 + 50;
	System.out.println(x);
	
	int sum1 = 100 + 50;        // 150 (100 + 50)
	System.out.println(sum1);
	int sum2 = sum1 + 250;      // 400 (150 + 250)
	System.out.println(sum2);
	int sum3 = sum2 + sum2;     // 800 (400 + 400)
	System.out.println(sum3);
	
	//Arithmetic operators
	
	int x1 = 10;
	int y1 = 3;
	System.out.println(x1 + y1); // 13
	System.out.println(x1 - y1); // 7
	System.out.println(x1 * y1); // 30
	System.out.println(x1 / y1); // 3
	System.out.println(x1 % y1); // 1
	int z = 5;
	++z;
	System.out.println(z); // 6
	--z;
	System.out.println(z); // 5
	
	int a = 10;
	int b = 3;
	System.out.println(a / b);   // Integer division, result is 3

	double c = 10.0d;
	double d = 3.0d;
	System.out.println(c / d);   // Decimal division, result is 3.333...

  //  incrementing and Decrementing
	int x2 = 5;

	++x2; // Increment x by 1
	System.out.println(x2); // 6
	
	int x3 = 5;

	--x3; // Decrement x by 1
	System.out.println(x3); // 4
	
	int x4 = 5;

	++x4; // Increment x by 1 (x becomes 6)
	--x4; // Decrement x by 1 (x becomes 5 again)

	System.out.println(x4); // 5
	
	int peopleInRoom = 0;
	// 3 people enter
	peopleInRoom++;
	peopleInRoom++;
	peopleInRoom++;

	System.out.println(peopleInRoom); // 3

	// 1 person leaves
	peopleInRoom--;

	System.out.println(peopleInRoom); // 2
	
	//Assignment Operators
	
	int x11 = 10;
	System.out.println(x11); 
	
	int x12 = 10;
	x12 += 5;
	System.out.println(x12); 
	
	int savings = 100; 
	savings += 50; // add 50 to savings
	System.out.println("Total savings: " + savings);
	
	//Comparison
	int ab = 5;
	int av = 3;
	System.out.println(ab > av);
	
	int age = 18;

	System.out.println(age >= 18); // true, old enough to vote
	System.out.println(age < 18);
	
	int passwordLength = 5;
    System.out.println(passwordLength >= 8); // false, too short
	System.out.println(passwordLength < 8);
	
	//logical
	
	boolean isLoggedIn = true;
	boolean isAdmin = false;

	System.out.println("Regular user: " + (isLoggedIn && !isAdmin));
	System.out.println("Has access: " + (isLoggedIn || isAdmin));
	System.out.println("Not logged in: " + (!isLoggedIn));
	
	int x111 = 5;
    System.out.println(x111 > 3 || x111 < 4);
	
	//Precedence
    int result1 = 2 + 3 * 4;     // 2 + 12 = 14
    int result2 = (2 + 3) * 4;   // 5 * 4 = 20

    System.out.println(result1);
    System.out.println(result2);
	
    int result3 = 10 - 2 + 5;    // (10 - 2) + 5 = 13
    int result4 = 10 - (2 + 5);  // 10 - 7 = 3

    System.out.println(result3);
    System.out.println(result4);

	}

}
