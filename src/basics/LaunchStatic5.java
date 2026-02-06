package basics;
class Beta
{
	static void disp() {
		
		System.out.println("static method");

	}
	void show() {
		System.out.println("non static block");

	}
}
public class LaunchStatic5 
{

	public static void main(String[] args) 
	{
		Beta.disp();
		Beta beta= new Beta();
		beta.show();
		beta.disp();
	}

}
