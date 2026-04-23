package OOPJavaEx;

public class variableExample {

	int id;
	String fname;
	static String clgname="thane";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		variableExample obj=new variableExample();
		
		obj.SData(1, "ahgds");
		obj.display();
		
		variableExample obj1 = new variableExample();
		obj1.SData(2,"new");
		obj1.display();

	}
	public void SData(int r, String name)
	{
		id=r;
		fname=name;
		
	}
	public void display()
	{
		System.out.println("id is"+id);
		System.out.println("name is"+fname);
		System.out.println("clg name" +clgname);
	}

}
