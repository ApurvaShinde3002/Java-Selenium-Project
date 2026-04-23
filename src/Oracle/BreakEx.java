package Oracle;

public class BreakEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//break
		for (int i = 0; i < 10; i++) {
			  if (i == 4) {
			    break;
			  }
			  System.out.println(i);
			}
		
		//Continue
		for (int i = 0; i < 10; i++) {
			  if (i == 4) {
			    continue;
			  }
			  System.out.println(i);
			}
		
		for (int i = 0; i < 6; i++) {
			  if (i == 2) {
			    continue;
			  }
			  if (i == 4) {
			    break;
			  }
			  System.out.println(i);
			//Break and Continue in While Loop
			  
			  int i1 = 0;
			  while (i1 < 10) {
			    System.out.println(i1);
			    i1++;
			    if (i1 == 4) {
			      break;
			    }
			  }
			   

			//  Continue Example
			  int i2 = 0;
			  while (i2 < 10) {
			    if (i2 == 4) {
			      i2++;
			      continue;
			    }
			    System.out.println(i2);
			    i2++;
			  }	  
			 
			}

	}

}
