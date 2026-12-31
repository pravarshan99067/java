import java.util.Scanner;

class TwosComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.next();

        String ones = "";

        for (int i = 0; i < binary.length(); i++) {
            ones += binary.charAt(i) == '0' ? '1' : '0';
        }

        String twos = "";
        int carry = 1;

        for (int i = ones.length() - 1; i >= 0; i--) {
            int sum = (ones.charAt(i) - '0') + carry;

            twos = (sum % 2) + twos;
            carry = sum / 2;
        }

        System.out.println("1's Complement = " + ones);
        System.out.println("2's Complement = " + twos);

        String result = "";
        carry = 0;

        for (int i = binary.length() - 1; i >= 0; i--) {
            int sum = (binary.charAt(i) - '0')
                    + (twos.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Verification = " + result);
        System.out.println(carry == 1
                ? "Verified: Result is zero"
                : "Verification failed");
    }
}