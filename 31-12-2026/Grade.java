
import java.util.Scanner;

class Grade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char grade;

        System.out.print("Enter your grade: ");
        grade = sc.next().charAt(0);

        switch(grade) {

            case 'A':
                System.out.println("Performance: Excellent");
                System.out.println("Remarks: Outstanding work");
                break;

            case 'B':
                System.out.println("Performance: Very Good");
                System.out.println("Remarks: Keep it up");
                break;

            case 'C':
                System.out.println("Performance: Good");
                System.out.println("Remarks: Can improve");
                break;

            case 'D':
                System.out.println("Performance: Average");
                System.out.println("Remarks: Work harder");
                break;

            case 'F':
                System.out.println("Performance: Fail");
                System.out.println("Remarks: Need more practice");
                break;

            default:
                System.out.println("Invalid grade");
        }

        sc.close();
    }
}
