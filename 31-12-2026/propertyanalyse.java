
import java.util.Scanner;

class propertyanalyse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, choice, rev = 0, rem, temp;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");

        System.out.print("Enter choice: ");
        choice = sc.nextInt();

        switch(choice) {

            case 1:
                if(n > 0)
                    System.out.println("Positive number");
                else if(n < 0)
                    System.out.println("Negative number");
                else
                    System.out.println("Zero");
                break;

            case 2:
                if(n % 2 == 0)
                    System.out.println("Even number");
                else
                    System.out.println("Odd number");
                break;

            case 3:
                if(n % 5 == 0)
                    System.out.println("Divisible by 5");
                else
                    System.out.println("Not divisible by 5");
                break;

            case 4:
                temp = n;

                if(n < 0) {
                    System.out.println("Not Palindrome");
                    break;
                }

                while(n > 0) {
                    rem = n % 10;
                    rev = rev * 10 + rem;
                    n = n / 10;
                }

                if(temp == rev)
                    System.out.println("Palindrome");
                else
                    System.out.println("Not Palindrome");
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
