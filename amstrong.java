import java.util.Scanner;
class amstrong
{
	 public static void main(String args[])
	 {
		int sum=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		int digit=0;
		int t=n;
		while (t!=0)
		{
			t=t/10;
			digit++;
		}
		System.out.println("no of digits"+ digit );
		t=n;
		while(t!=0)
		{
			int r=t%10;
			sum=sum+(int)Math.pow(r,digit);
			t=t/10;
		}
		if(sum==n)
			System.out.println(" number is amstrong");
		else
			System.out.println("number is not amstrong");
		
	 }
}