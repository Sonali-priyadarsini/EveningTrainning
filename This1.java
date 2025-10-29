class  Newprogram1
{
    Newprogram1(int X)
	{
		this();
		System.out.println("the number is " +X);
	}
	Newprogram1()
	{
		System.out.println("i'm a no arg constr");
	}
}  


class This1
{
	public static void main(String args[])
	{
		Newprogram1 s1=new Newprogram1(10);
	}
}