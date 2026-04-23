package Oracle;

public class Loopinstmt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	

	
		        //while
		        //
		        // while(condition)
		        // {
		        //   stnt;
		        //   inc/dec;
		        // }

		        int i = 0;
		        while (i < 10) //true
		        {
		            System.out.println(i);
		            i++;
		        }

		        i = 0;
		        while (i > 10) //false
		        {
		            System.out.println(i);
		            i++;
		        }

		        i = 10;
		        while (i > 0) //true
		        {
		            System.out.println(i);
		            --i;
		        }

		        i = 10;
		        while (i > 0) //true
		        {
		            System.out.println(i);
		            // i--;
		            // i=i-1;
		            i -= 2;
		        }

		        i = 0;
		        while (i < 50)
		        {
		            if (i == 10)
		            {
		                break;
		            }
		            System.out.println(i);
		            i++;
		        }

		        //do while
		        //
		        // do {
		        //   stnt;
		        //   inc/dec;
		        // }while(condition);

		        int no = 0;
		        do {
		            System.out.println(no);
		            no++;
		        } while (i < 10);

		        no = 10;
		        do {
		            System.out.println(no);
		            no++;
		        } while (i < 10);

		        no = 10;
		        do {
		            System.out.println(no);
		            --no;
		        } while (no > 0);

		        no = 50;
		        do {
		            if (no == 10)
		            {
		                break;
		            }
		            System.out.println(no);
		            --no;
		        } while (no > 0);

		        //for
		        // for(init;condition;inc/dec)
		        // {
		        //   stst;
		        // }

		        for (int j = 0; j < 10; j++)
		        {
		            System.out.println(j);
		        }

		        for (int j = 10; j > 0; j--)
		        {
		            System.out.println(j);
		        }
		    
           
	//for
	// for(init;condition;inc/dec)
	// {
	//   stst;
	// }

	for(int j=0;j<10;j++)
	{
	    System.out.println(j);
	}

	for(int j=10;j>0;j--)
	{
	    System.out.println(j);
	}

	//nested for loop
	for(i=0;i<3;i++)
	{
	    for(int j=0;j<3;j++)
	    {
	        System.out.println(i+"  "+j);
	    }
	}

	int countdown = 3;

	while (countdown > 0) {
	  System.out.println(countdown);
	  countdown--;
	}

	System.out.println("Happy New Year!!");
	
	
	int dice = 1;

	while (dice <= 6) {
	  if (dice < 6) {
	    System.out.println("No Yatzy.");
	  } else {
	    System.out.println("Yatzy!");
	  }
	  dice = dice + 1;
	}
	
	for (int i1 = 0; i1 < 5; i1++) {
		  System.out.println(i1);
		}
	
	
	
	// Outer loop
	for (int i2 = 1; i2 <= 2; i2++) {
	  System.out.println("Outer: " + i2); // Executes 2 times
	  
	  // Inner loop
	  for (int j = 1; j <= 3; j++) {
	    System.out.println(" Inner: " + j); // Executes 6 times (2 * 3)
	  }
	} 
	//for each loop
	String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};

	for (String car : cars) {
	  System.out.println(car);
	}
	
	int[] numbers = {10, 20, 30, 40};

	for (int num : numbers) {
	  System.out.println(num);
	}
	
	}
}


