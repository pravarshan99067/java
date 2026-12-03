class P4{
    int a;
    byte b;
    short c;
    long d;
    double e;
    float f;
    boolean g;
    char h;
    String i;
    public void print()
    {
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);
        System.out.println(h);
        System.out.println(i);

    }
    public static void main(String[] args) {
        P4 obj = new P4();
        obj.print();
    }
    
}