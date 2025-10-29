class Employee
{
	Employee(int a,String b,int c)
	{
	   System.out.println("roll no" + a +"name is"+ b +"salary is"+c);
	}
	
}

class classEmp
{
	public static void main(String[] args)
	{
	Employee ob1=new Employee(331,"kalia",45000);
	Employee ob2=new Employee(332,"Tapu",78000);
	Employee ob3=new Employee(333,"puja",90000);
	Employee ob4=new Employee(334,"usha",95000);
	}
}