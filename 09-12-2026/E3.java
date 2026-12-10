import java.util.Scanner;
class E3{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int r,c;
        System.out.println("enter rows:");
        r=sc.nextInt();
        System.out.println("enter columns:");
        c=sc.nextInt();
        int [][] a=new int[r][c];
        System.out.println("enter elements of 2d array:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("elements of 2d array are:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}