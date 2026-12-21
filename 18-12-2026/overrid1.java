class A
{
    private void display()
    {
        System.out.println("Class A");
    }
}
class B extends A
{
     void display()
    {
        System.out.println("Class B");
    }
}
class overrid1
{
    public static void main(String args[])
    {
        A obj = new B();
        obj.display();
    }
}