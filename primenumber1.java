import java.util.Scanner;
class primenumber1
{
	public static void main(Strings args[])
	{
		int sum=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		int i;
		for (int i=1; i<n; i++)
		{
			int flag=0;
			for(int j=2;j<i;j++)
			{
				if(i%j==0)
				{
					flag =1;
					break;
				}
			}
		}
		if (flag==0){
			System.out.println(i);
		sum=sum+i;}
		System.out.println(sum);
	}
}	
     
