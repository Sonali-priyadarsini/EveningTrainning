class boy
{
	boy(int a, String b)
	{
		System.out.println("rool  no1"+a+"  "+"name is"+b);
	}
	boy(float c,int f)
	{
		System.out.println("rool  no1"+c+"  "+"name is"+f);

	}
	boy(int e,float k)
	{
		System.out.println("rool  no1"+e+"  "+"name is"+k);
	}
}




class labloaded
{
	public static void main( String args[])
	{
	boy  s1=new boy(23,"rakesh");
	boy  s2=new boy(24.5f,34);
	boy  s3=new boy(25,34.7f);
	}
}