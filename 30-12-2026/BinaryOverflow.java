import java.util.Scanner;

class BinaryOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        System.out.print("Enter bit size: ");
        int size = sc.nextInt();

        while (a.length() < size)
            a = "0" + a;

        while (b.length() < size)
            b = "0" + b;

        String result = "";
        int carry = 0;

        for (int i = size - 1; i >= 0; i--) {

            int bit1 = a.charAt(i) - '0';
            int bit2 = b.charAt(i) - '0';

            int sum = bit1 + bit2 + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Binary Sum = " + result);

        System.out.println(carry == 1
                ? "Overflow occurred"
                : "No overflow");
    }
}