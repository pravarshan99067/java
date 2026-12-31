
import java.util.Scanner;

class Primesearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int start, end, count;

        System.out.print("Enter starting limit: ");
        start = sc.nextInt();

        System.out.print("Enter ending limit: ");
        end = sc.nextInt();

        for(int i = start; i <= end; i++) {

            if(i < 2)
                continue;

            count = 0;

            for(int j = 1; j <= i; j++) {
                if(i % j == 0)
                    count++;
            }

            if(count != 2)
                continue;

            System.out.print(i + " ");

            if(i >= 50)
                break;
        }

        sc.close();
    }
}
