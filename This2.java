class Student
{
	void moon()
	{
		System.out.println("hilyyeee");
	}
	void non()
	{
		moon();
	}
}
class This2
{
	public static void main(String args[])
	{
		Student s1=new Student();
		s1.non();
	}
}