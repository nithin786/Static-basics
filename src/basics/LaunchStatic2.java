package basics;
class Alpha
{
	static int num1;
	
	int num2;
	
	static
	{
		num1= 4;
		
		System.out.println("Static block");

	}
	
	{
		System.out.println("java block---> non static block");

	}
	
	Alpha() 
	{
		num2 = 5;
		System.out.println("Aplha constructor");

	}
	
	 static void disp() 
	{
		System.out.println("non static display method");
		System.out.println(num1);
	
	}
	void disp1() 
	{
		System.out.println("non static display method");
		System.out.println(num1);
		System.out.println(num2);

	}
	
}
public class LaunchStatic2
{

	public static void main(String[] args)
	{
		
		System.out.println("main method");
		Alpha alpha = new Alpha();
		alpha.disp1();

	}

}
