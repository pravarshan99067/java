import java.util.Scanner;
class E4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int r1,c1;
        System.out.println("enter rows of first matrix:");
        r1=sc.nextInt();
        System.out.println("enter columns of first matrix:");
        c1=sc.nextInt();
        int r2,c2;
        System.out.println("enter rows of second matrix:");
        r2=sc.nextInt();
        System.out.println("enter columns of second matrix:");
        c2=sc.nextInt();
        int [][] a =new int[r1][c1];
        int [][] b =new int[r2][c2];
        int [][] c =new int[r1][c2];
        System.out.println("enter elements of first matrix:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter elements of second matrix:");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                b[i][j] = sc.nextInt();
            }
        }
        System.out.println("added matrices:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                c[i][j] = a[i][j] +b[i][j];
            }
        }
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    

    }
}