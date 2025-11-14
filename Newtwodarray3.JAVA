import java.util.Scanner;
class Newtwodarray3
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the row size");
		int row=sc.nextInt();
		System.out.print("enter the column size");
		int column=sc.nextInt();
		int [][] arr=new int[row][column];
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<column;j++)
			{
				arr[i][j]=sc.nextInt();
			}
			
		}
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<column;j++)
			{
				if(j==0 || j==arr.length-1)
				System.out.print(" "+arr[i][j]);
			    else
					System.out.print(" "+"X");
				
			}
			System.out.println();
		}
	}
	
}