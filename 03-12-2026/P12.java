class main
{
    public int a;
     void print()
    {
        System.out.println(a);

    }
}
class P12
{
    public static void main(String args[])
    {
        main obj = new main();
        obj.a = 10;
        obj.print();
    }
}