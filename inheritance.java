class calculation

    {
      
       public  void addition(int x,int y){
           int z=x+y;
            System.out.println("The sum of the given numbers: "+z);

        }
       public  void substraction(int x,int y){
            int z=x-y;
            System.out.println("The difference between the given numbers: "+z);
        }
    }
class inheritance extends calculation{
      public void multiplication(int x,int y){
        int z=x*y;
        System.out.println("the product of the given numbers:"+z);}
         public static void main(String args[]){
        int a=20;
        int b=10;
        inheritance ob1=new inheritance();
        ob1.addition(a,b);
        ob1.substraction(a,b);
        ob1.multiplication(a,b);
    }
}
