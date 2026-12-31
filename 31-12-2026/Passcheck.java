
import java.util.Scanner;

class Passcheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String password = "java123";
        String input;

        for(int i = 1; i <= 3; i++) {

            System.out.print("Enter password: ");
            input = sc.next();

            if(input.equals(password)) {
                System.out.println("Login Successful");
                break;
            }
            else {
                System.out.println("Wrong password");
            }

            if(i == 3)
                System.out.println("Maximum attempts reached");
        }

        sc.close();
    }
}
