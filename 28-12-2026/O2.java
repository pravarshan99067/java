public class O2 {
    public static void main(String[] args) {
        int a = 10;

        int b = a++ + ++a;

        System.out.println(a);
        System.out.println(b);
    }
}