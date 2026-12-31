
import java.util.Scanner;

class Stumarks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int marks, sum = 0, count = 0;

        for(int i = 1; i <= 10; i++) {

            System.out.print("Enter student " + i + " marks: ");
            marks = sc.nextInt();

            if(marks == -1)
                break;

            if(marks < 0 || marks > 100)
                continue;

            sum = sum + marks;
            count++;
        }

        if(count > 0) {
            double avg = (double)sum / count;
            System.out.println("Total valid students: " + count);
            System.out.println("Average marks: " + avg);
        }
        else {
            System.out.println("No valid marks entered");
        }

        sc.close();
    }
}
