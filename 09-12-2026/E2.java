import java.util.Scanner;
class E2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int [][] a = new int[2][2];
        System.out.println("Enter the elements of the 2D array:");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("The elements of the 2D array are:");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.print(a[i][j] +" ");
            }
            System.out.println();
        }
    }
}