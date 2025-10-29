import java.util.Scanner;
class Amstrong1
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int m = sc.nextInt();
		for(int i=1;i>=m;i++)
		{
			int sum=0;
			int temp=i;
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