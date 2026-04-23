package Oracle;

public class Operation {
	public static void main(String[] args) {
		
		//arithmetic operator
		
		int a = 10;
		int b = 20;
		int sum = a+b;
		System.out.println(sum);
		
		int sub = a-b;
		System.out.println(sub);
		
		int mul = a*b;
		System.out.println(mul);
		
		int div = a/b;
		System.out.println(div);
		
		int mod = a%b;
		System.out.println(mod);
		
		a=10;
		System.out.println(++a);
		b=20;
		System.out.println(--b);
		
		// assignment operator
		//int c = a+b;
		//a= a+b;
		
		System.out.println(a+=b);
		
		//a=a-b;
		System.out.println(a-=b);
		
		//a=a*b;
		System.out.println(a*=b);
		
		//a=a/b;
		System.out.println(a/=b);
		
		//comparison
		
		boolean result = a>b;
		System.out.println(result);
		
		result = a<b;
		System.out.println(result);
		
		result = a==b;
		System.out.println(result);
		
		result=a!=b;
		System.out.println(result);
		
		result =a>=b;
		System.out.println(result);
		
		result =a<=b;
		System.out.println(result);
		
		
	}

}
