import java.util.Scanner;

class ConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String binary = "";

        while (n > 0) {
            binary = (n % 2) + binary;
            n = n / 2;
        }

        int count = 0;
        int max = 0;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '1') {
                count++;
                max = count > max ? count : max;
            } else {
                count = 0;
            }
        }

        System.out.println("Binary = " + binary);
        System.out.println("Consecutive 1s = " + max);
    }
}