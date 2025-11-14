import java.util.Scanner;
class Newtwodarray9
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the row size");
		int row=sc.nextInt();
		System.out.print("enter the column size");
		int column=sc.nextInt();
		//int temp=0;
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
				System.out.print(" "+arr[i][j]);
			}
			System.out.println();
		}
			
				for(int i=0;i<arr.length;i++)
				{
					int temp= arr[i][0];
					arr[i][0]=arr[i][arr.length-1];
					arr[i][arr.length-1]=temp;
				}
			
		        for(int i=0;i<row;i++)
				{
				for(int j=0;j<column;j++)
				{
					System.out.print(" "+arr[i][j]);
				}
					System.out.println();
				}
			
		     }
	}
		
	

