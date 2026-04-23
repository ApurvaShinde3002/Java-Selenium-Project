package OOPJavaEx;

public class ClassEx {
	
	static int a=10;
	int b=30;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	   // int a=10;
		//syntax 
		//classname obiname= new classname();
		ClassEx obj = new ClassEx();
		  System.out.println(a);
		  System.out.println(obj.b);
		  
		  staticmethod();
		  
	

		    
	}
	public static void staticmethod()
	{
		System.out.println("Static method");
	}

}
