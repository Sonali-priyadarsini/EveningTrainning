class csed
{
	int a=10;
	int b=20;
	void display()
	{
		System.out.println("i am a method of csed");
	}
}
class csee
{
	int a=47;
	int b=45;
	void display()
	{
		System.out.println("i am a method of csee");
	}
}
class program1
{
	public static void main(String[]  args)
	{
		csed ob1=new csed();
		csee ob2=new csee();
		System.out.println(ob1.a);
		System.out.println(ob2.b);
		ob1.display();
		ob2.display();
		
	}

}