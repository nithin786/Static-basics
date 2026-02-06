package basics;
class Alien
{
	int num;
	static int count;
	{
		count++;
	}
	Alien (int num)
	{
		this.num=num;
	}
	Alien()
	{
		num=21;		
	}
}
public class LaunchStatic3 
{
	public static void main(String[] args) 
	{
		Alien alien = new Alien();
		System.out.println(alien.count);		
		Alien alien2 = new Alien();
		System.out.println(alien.count);
	}
}
