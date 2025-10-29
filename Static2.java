class Amstrong1
{
	public static void main(String args[])
	{
		for(int i=1;i>=1000;i++)
		{
			int m;
			int sum=0;
			int digit=0;
			 m=i;
			while(m!=0)
			{
				m=m/10;
				digit++;
			}
			while(m!=0)
			{
				int r=m%10;
				sum=sum+(int)Math.pow(r,digit);
				 m=m/10;
			}
			if(sum==i)
				System.out.println(i);
		}
	}
}