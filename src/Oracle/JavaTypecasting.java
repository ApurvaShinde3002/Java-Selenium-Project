package Oracle;

public class JavaTypecasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//Widening Casting (automatic) - converting a smaller type to a larger type size
		//byte -> short -> char -> int -> long -> float -> double

		//Narrowing Casting (manual) - converting a larger type to a smaller type size
		//double -> float -> long -> int -> char -> short -> byte
//	Widening Casting	
	int myInt = 9;
	double myDouble = myInt;//Automatic casting: int to double
	
	System.out.println(myInt);
	System.out.println(myDouble);
// 	Narrowing Casting
	double myDouble1 = 9.78d;
	int myInt1 = (int) myDouble; // Manual casting: double to int

	System.out.println(myDouble1); // Outputs 9.78
	System.out.println(myInt1);    // Outputs 9
	
	// Set the maximum possible score in the game to 500
	int maxScore = 500;

	// The actual score of the user
	int userScore = 423;

	/* Calculate the percentage of the user's score in relation to the maximum available score.
	Convert userScore to double to make sure that the division is accurate */
	double percentage = (double) userScore / maxScore * 100.0d;

	System.out.println("User's percentage is " + percentage);
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
