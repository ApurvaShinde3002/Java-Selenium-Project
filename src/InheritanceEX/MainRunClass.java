package InheritanceEX;

public class MainRunClass extends TwoCLass{

	public void AnimalMain()
	{
		System.out.println("Main method");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MainRunClass obj = new MainRunClass();
		obj.AnimalMain();
		obj.animalDog();
		obj.animalCat();
		
	}

}
