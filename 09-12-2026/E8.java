import java.util.Scanner;
class E8{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int r1,c1;
        System.out.println("enter row of a first matrix:");
        r1=sc.nextInt();
        System.out.println("enter column of a first matrix:");
        c1=sc.nextInt();
        int r2,c2;
        System.out.println("enter row of a second matrix:");
        r2=sc.nextInt();
        System.out.println("enter column of a second matrix:");
        c2=sc.nextInt();
        if(c1==r2){
            int [][] a = new int[r1][c1];
            int [][] b = new int[r2][c2];
            int [][] c = new int[r1][c2];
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
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                c[i][j] =0;
                for(int k=0;k<c1;k++){
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        System.out.println("resultant matrix:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
        }
        else{
            System.out.println("matrix multiplication is not possible");
        }
    

    }
}