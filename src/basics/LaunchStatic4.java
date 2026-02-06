package basics;

import java.util.Scanner;

class Farmer
{
	float pa;
	float si;
	float td;
	
	static float ri;
	static {
		ri=3.56f;
	}
	
	
	void input()
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the required loan amount required ");
		pa=scanner.nextFloat();
		System.out.println("Enter the requried time to pay ");
		td=scanner.nextFloat();
				
	}
	void findSi() 
	{
		si=(pa*td*ri)/100.0f;
	}
	void disp() 
	{
		System.out.println("The SI is " + si);

	}
}
public class LaunchStatic4 
{

	public static void main(String[] args) 
	{
		System.out.println("Welcome to loan application ");

		Farmer farmer1= new Farmer();
		farmer1.input();
		farmer1.findSi();
		farmer1.disp();
		
		Farmer farmer2= new Farmer();
		farmer2.input();
		farmer2.findSi();
		farmer2.disp();
		
		Farmer farmer3= new Farmer();
		farmer3.input();
		farmer3.findSi();
		farmer3.disp();
		
		
	}

}
