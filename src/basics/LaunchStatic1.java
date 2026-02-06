package basics;




public class LaunchStatic1
{

	static int a;
	static 
	{
		a=4;
		System.out.println("static block");

	}
	public static void main(String[] args) 
	{
		System.out.println("main method " + a);
//		a=43;
//		System.out.println(a);


	}

}
