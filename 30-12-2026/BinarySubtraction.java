import java.util.Scanner;

class BinarySubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();

        while (a.length() < b.length())
            a = "0" + a;

        while (b.length() < a.length())
            b = "0" + b;

        String ones = "";

        for (int i = 0; i < b.length(); i++) {
            ones += b.charAt(i) == '0' ? '1' : '0';
        }

        String twos = "";
        int carry = 1;

        for (int i = ones.length() - 1; i >= 0; i--) {
            int sum = (ones.charAt(i) - '0') + carry;
            twos = (sum % 2) + twos;
            carry = sum / 2;
        }

        String result = "";
        carry = 0;

        for (int i = a.length() - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (twos.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Result = " + result);
    }
}