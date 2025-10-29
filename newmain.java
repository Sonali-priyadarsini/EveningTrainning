import java.util.*;
class Rect
{
	int length;
	float breadth;
	void insertData(int n, int f)
	{
		length=n;
		breadth=f;
	}
	void displayArea()
	{
	System.out.println(length*breadth);
	}
}
class newmain{
	public static void main(String[] args)
	{  
	    Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the length");
	    int n=Sc.nextInt();
	    System.out.println("Enter the bradth");
		int f=Sc.nextInt();
		System.out.println("area is");
	   
	    Rect ob1=new Rect();
		ob1.insertData(n,f);
		ob1.displayArea();
	}
	
}