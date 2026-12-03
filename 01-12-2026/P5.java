import java.util.Scanner;
class P3{
    P3(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter X value: ");
        int x = sc.nextInt();
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
    }
    void display(){
        int result = 1;
        for(int i = 1; i <= n; i++){
            result *= x;
             System.out.println(result+"");
        }
    }
       public static void main(String[] args) {
        P3 obj = new P3();
    }
}