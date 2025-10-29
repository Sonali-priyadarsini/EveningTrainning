class fibonacciseries
{
    public  static void main(String args[])

    {
        int n=10;
        int first=0;
        int second =1;
        System.out.println("Fibbonacci serkies up to" +n+"terms: ");
        for (int i=1;i<=n;i++)
        {
         System.out.println(first+ "  ");
         int next=first+second;
         second=next;
        }
    }
}