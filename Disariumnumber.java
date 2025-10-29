class Disariumnumber
{
    public static void main(String args[])
    {
        int num=135;
        int temp=num;
        int n=num;
        int sum=0;
        int count=0;
        while (n > 0)
        {
            count++;
            n /=10;

        }
         n=num;
        while(n>0)
        {
            int digit=n%10;
            sum += Math.pow(digit,count);
            count--;
            n/=10;
        }
        if (sum==num){
           System.out.println(num+" "+"is a Disariumnumber");
        }
        else
           System.out.println("is not a Disariumnumber");
}
}