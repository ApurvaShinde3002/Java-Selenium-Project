package Oracle;

public class ConditionalStml {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//if
//		syntax
//		variable
//		if(condition)
//		{
//			stmt;
//		}

		int i = 10;
		//true
		if(i>5) //if u r condition is true that time u r program enter inside if block
		{
			System.out.println("i greater than 5");
		}
		
		// false
		if(i<5)
		{
			System.out.println("i less than 5");
		}
		
		// if-else
		
//	variable 
//	if(condition)
//	{
//		stmt;
//	}
//	else
//	{
//		stmt;
//	}
//		
		i = 5;
		if(i<14)//true
		{
			System.out.println("i is less than 14");
		}
		else 
		{
			System.out.println("i is greater than 14");
		}
		
		//false
		i=5;
		if(i<4)//false
		{
			System.out.println("i is less than 14");
		}
		else
		{
			System.out.println("i is greater than 14");
		}
		//find out odd no
		int num = 7;// false
		if(num % 2==0)
		{
			System.out.println("Even number");
		}
		else
		{
			System.out.println("Odd number");
		}
		//find out even no
		int x = 8;// true
		if(x % 2==0)
		{
			System.out.println("Even number");
		}
		else
		{
			System.out.println("Odd number");
		}
		
		// find out positive no
		int number =6;// true
		if(number > 0)
		{
			System.out.println("the number is positive");
		}
		else
		{
			System.out.println("the number is negative");
		}
		
		// find out negative no
		int number1 =-6;// true
		if(number1 > 0)//false
		{
			System.out.println("the number is positive");
		}
		else
		{
			System.out.println("the number is negative");
		}
		
		//find out adult and child
		
		int age = 21;// true
		if(age > 18)
		{
			System.out.println("age is adult");
		
		}
		else
		{
			System.out.println("age is child");
		}
		
		int age1= 17;// false
		if(age1 > 18)
		{
			System.out.println("age is adult");
		
		}
		else
		{
			System.out.println("age is child");
		}
		
		// print morning and night
		int time = 12;// false
		if(time >= 10 && time <=10)
		{
			System.out.println("Good Morning");
		}
		else
		{
			System.out.println("Good Night");
		}
		
		// print morning and night
				int time1 = 8;// true
				if(time1 >= 1 && time1 <=10)
				{
					System.out.println("Good Morning");
				}
				else
				{
					System.out.println("Good Night");
				}
				
//		// eligible for vote or not
		int Age = 16;//false
		if(Age >=18)
		{
			System.out.println("Eligible for vote");

		}
		else
		{
			System.out.println("Not eligible for vote");
		}
		
		int Age1 = 20;//true
		if(Age1 >=18)
		{
			System.out.println("Eligible for vote");

		}
		else
		{
			System.out.println("Not eligible for vote");
		}
		
		
		// if-else if
//		syntax 
//		
//		if(condition)
//		{
//			stmy;
//		}
//		else if(condition)
//		{
//			stmt;
//		}
//		else if(condition)
//		{
//			stmt;
//		}
//		else {
//			stmt;
//		}
		
		int a=10;
		if(a>5)//true
		{
			System.out.println("a is greater");
		}
		else if(a<5)
		{
			System.out.println("a is less");
		}
		else
		{
			System.out.println("a is equal");
		}
		
		int a1=5;
		if(a1>5)//false
		{
			System.out.println("a is greater");
		}
		else if(a1<5)
		{
			System.out.println("a is less");
		}
		else
		{
			System.out.println("a is equal");
		}
		

		int a2=10;
		if(a2>15)//false
		{
			System.out.println("a is greater");
		}
		else if(a2>5)
		{
			System.out.println("a is less");
		}
		else
		{
			System.out.println("a is equal");
		}
		// child,adult,old
		int age11 = 45;

		if (age11 < 18) {
		    System.out.println("Child");
		}
		else if (age11 >= 18 && age11 < 60) {
		    System.out.println("Adult");
		}
		else {
		    System.out.println("Old");
		}

		int age111 = 10;

		if (age111 < 18) {
		    System.out.println("Child");
		}
		else if (age111 >= 18 && age111 < 60) {
		    System.out.println("Adult");
		}
		else {
		    System.out.println("Old");
		}

		int Ag = 70;

		if (Ag < 18) {
		    System.out.println("Child");
		}
		else if (Ag >= 18 && Ag < 60) {
		    System.out.println("Adult");
		}
		else {
		    System.out.println("Old");
		}

		
		int N = 0;

		if (N > 0) {
		    System.out.println("Positive number");
		}
		else if (N < 0) {
		    System.out.println("Negative number");
		}
		else {
		    System.out.println("Equal to zero");
		}
		
		
		int N1 = -78;

		if (N1 > 0) {
		    System.out.println("Positive number");
		}
		else if (N1 < 0) {
		    System.out.println("Negative number");
		}
		else {
		    System.out.println("Equal to zero");
		}
		
		int N12 = 78;

		if (N12 > 0) {
		    System.out.println("Positive number");
		}
		else if (N12 < 0) {
		    System.out.println("Negative number");
		}
		else {
		    System.out.println("Equal to zero");
		}
		//nested if
		i=5;
		if(i>1)
		{
			System.out.println("a is greater");
			if(i==5)
			{
				System.out.println("a is equal");
			}
		}
		
		
		// nested if
		i = 5;
		if (i > 1)
		{
		    System.out.println(" i is greater");
		    if (i == 5)
		    {
		        System.out.println("i is equal ");
		    }
		}

		i = 5;
		if (i > 1)
		{
		    System.out.println(" i is greater");
		    if (i < 4)   // false
		    {
		        System.out.println("i is less ");
		    }
		    else
		    {
		        System.out.println("i is greater");
		    }
		}

		i = 5;
		if (i > 15)   // false
		{
		    System.out.println(" i is greater");
		    if (i < 4)   // false
		    {
		        System.out.println("i is less ");
		    }
		    else
		    {
		        System.out.println("i is greater");
		    }
		}
		else
		{
		    System.out.println("i is less");
		    if (i == 5)   // true
		    {
		        System.out.println("i is equal");
		    }
		}

		i = 5;
		if (i > 15)   // false
		{
		    System.out.println(" i is greater");
		    if (i < 4)   // false
		    {
		        System.out.println("i is less ");
		    }
		    else
		    {
		        System.out.println("i is greater");
		    }
		}
		else
		{
		    System.out.println("i is less");
		    if (i < 5)   // false
		    {
		        System.out.println("i is not less");
		    }
		    else
		    {
		        System.out.println("i is equal");
		    }
		}

		// if-else shorthand ternary operator
		i = 10;
		String res = (i > 15) ? "passed" : "failed";
		System.out.println(res);

			}
	
	

}
