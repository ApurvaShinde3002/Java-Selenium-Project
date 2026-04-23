package Oracle;

public class SwitchEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
//		//Switch
//		switch(expression)
//		{
//		case :
//			stmt;
//		break;
//		case :
//			stmt;
//			break;
//			default:
//				stmt;
//		}
//		
		int no = 15;
		
		switch(no)
		{
		case 1:
			System.out.println("first");
			break;
		case 2:
			System.out.println("second");
			break;
		case 3:
			System.out.println("third");
			break;
		case 4:
			System.out.println("four");
			break;
		case 5:
			System.out.println("five");
			break;
		default:
			System.out.println("invalid");
			
		}
		
		//without break
		no=1;
		switch(no)
		{
		case 1:
			System.out.println("first");
			
		case 2:
			System.out.println("second");
		
		case 3:
			System.out.println("third");
	
		case 4:
			System.out.println("four");
		
		case 5:
			System.out.println("five");
		
		default:
			System.out.println("invalid");
			
		
			char ch = 'f';
			
			switch(ch)
			{
			case 'a':
				System.out.println("first");
				break;
			case 'w':
				System.out.println("second");
				break;
			case 'c':
				System.out.println("third");
				break;
			case 'f':
				System.out.println("four");
				break;
			case 'h':
				System.out.println("five");
				break;
			default:
				System.out.println("invalid");
			}
				//ass weekday
				int day = 4;
		
				switch (day) 
				{
				  case 1:
				    System.out.println("Monday");
				    break;
				  case 2:
				    System.out.println("Tuesday");
				    break;
				  case 3:
				    System.out.println("Wednesday");
				    break;
				  case 4:
				    System.out.println("Thursday");
				    break;
				  case 5:
				    System.out.println("Friday");
				    break;
				  case 6:
				    System.out.println("Saturday");
				    break;
				  case 7:
				    System.out.println("Sunday");
				    break;
				
				    // month
			
				    }    
		    int month = 4;
			    switch (month) {
			      case 1:
			        System.out.println("January");
				        break;
				      case 2:
				    	  System.out.println("February");
			        break;
			      case 3:
			        System.out.println("March");
				        break;
				      case 4:
				        System.out.println("April");
				        break;
				      case 5:
			        System.out.println("May");
			        break;
				      case 6:
				        System.out.println("June");
				        break;
				      case 7:
				        System.out.println("July");
				        break;
				      case 8:
				        System.out.println("August");
				        break;
				      case 9:
				        System.out.println("September");
				        break;
				      case 10:
				        System.out.println("October");
				        break;
				      case 11:
				        System.out.println("November");
				        break;
				      case 12:
				        System.out.println("December");
				        break;
			    }

				}
				    int course = 2;

				    switch (course) {
				      case 1:
				        System.out.println("Software Testing");
				        break;
				      case 2:
				        System.out.println("Java");
				        break;
				      case 3:
				        System.out.println("Python");
				        break;
				      case 4:
				        System.out.println("Designing");
				        break;
				    }

				    char cha = 'a';

				    switch (cha) {
				      case 'a':
				      case 'e':
				      case 'i':
				      case 'o':
				      case 'u':
				        System.out.println("Vowel");
				        break;
				      default:
				        System.out.println("Not a vowel");
				    }
		
				    char cha1 = 'v';

				    switch (cha1) {
				      case 'a':
				      case 'e':
				      case 'i':
				      case 'o':
				      case 'u':
				        System.out.println("Vowel");
				        break;
				      default:
				        System.out.println("Not a vowel");
				    }

				    int a = 10;
				    int b = 5;
				    char operator = '+';

				    switch (operator) {
				      case '+':
				        System.out.println(a + b);
				        break;
				      case '-':
				        System.out.println(a - b);
				        break;
				      case '*':
				        System.out.println(a * b);
				        break;
				      case '/':
				        System.out.println(a / b);
				        break;
				      default:
				        System.out.println("Invalid operator");
				    }
				    int a1 = 10;
				    int b1 = 5;
				    char operator1 = '-';

				    switch (operator1) {
				      case '+':
				        System.out.println(a1 + b1);
				        break;
				      case '-':
				        System.out.println(a1 - b1);
				        break;
				      case '*':
				        System.out.println(a1 * b1);
				        break;
				      case '/':
				        System.out.println(a1 / b1);
				        break;
				      default:
				        System.out.println("Invalid operator");
				    
				    
				    
				    
				    
				    
				    }


				}
				
			}

		
	


