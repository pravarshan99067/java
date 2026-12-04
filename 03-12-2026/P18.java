import java.util.Scanner;
class leftshift{
    int[]a=new int[10];
    Scanner sc=new Scanner(System.in);
    void print(){
        System.out.println("enter 5 values:");
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        int temp=a[0];
        for(int i=0;i<4;i++){
            a[i]=a[i+1];
        }   
        a[4]=temp;
        System.out.println("array after left shift:");
        for(int i=0;i<5;i++){
            System.out.print(a[i]+" ");
        }
    }

}

class P18 {
    public static void main(String args[]){
        leftshift obj=new leftshift();
        obj.print();
    }
}