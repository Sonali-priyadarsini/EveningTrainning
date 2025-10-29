class Newstatic
{
	static int count=0;
	Newstatic()
	{
	  count++;
	  
	}
}
public class static1
{
	public static void main(String args[])
	{
		Newstatic s1=new Newstatic();
		Newstatic s2=new Newstatic();
		Newstatic s3=new Newstatic();
		Newstatic s4=new Newstatic();
		System.out.println(Newstatic.count);
	}
}