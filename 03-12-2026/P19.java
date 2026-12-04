import java.util.Scanner;
class rightshift{
    int[]a=new int[10];
    Scanner sc=new Scanner(System.in);
    void print(){
        System.out.println("enter 5 values:");
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("enter number of right shifts:");
        int n=sc.nextInt();
        for(int j=0;j<n;j++){
            int temp=a[4];
            for(int i=4;i>0;i--){
                a[i]=a[i-1];
            }
        }   
        a[0]=temp;
        System.out.println("array after right shift:");
        for(int i=0;i<5;i++){
            System.out.print(a[i]+" ");
        }
    }

}