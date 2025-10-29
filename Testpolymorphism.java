class parent
{
    void print(){
        System.out.println("parent class");
    }

}
class subclass1 extends parent
{
    void print()
    {
        System.out.println("subclass1");
    }

}
class subclass2 extends parent
{
    void print()
    {
        System.out.println("subclass2");
    }
}
class Testpolymorphism{
    public static void main(St ring args[])
    {
        parent a;
        a=new subclass1();
        a.print();
        parent b;
        b=new subclass2();
        b.print();
    }
}