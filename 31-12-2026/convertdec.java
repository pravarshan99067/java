
import java.util.Scanner;

class convertdec{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, r;
        int[] a = new int[32];

        System.out.print("Enter decimal number: ");
        n = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        String bin[] = {"0","1"};
        String oct[] = {"0","1","2","3","4","5","6","7"};
        String hex[] = {"0","1","2","3","4","5","6","7",
                        "8","9","A","B","C","D","E","F"};

        int i = 0;

        switch(ch) {

            case 1:
                while(n > 0) {
                    r = n % 2;
                    a[i] = r;
                    i++;
                    n = n / 2;
                }

                for(int j = i-1; j >= 0; j--)
                    System.out.print(bin[a[j]]);
                break;

            case 2:
                while(n > 0) {
                    r = n % 8;
                    a[i] = r;
                    i++;
                    n = n / 8;
                }

                for(int j = i-1; j >= 0; j--)
                    System.out.print(oct[a[j]]);
                break;

            case 3:
                while(n > 0) {
                    r = n % 16;
                    a[i] = r;
                    i++;
                    n = n / 16;
                }

                for(int j = i-1; j >= 0; j--)
                    System.out.print(hex[a[j]]);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}
