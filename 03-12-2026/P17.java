import java.util.Scanner;
class thirdsmallest{
    int a[]=new int[10];
    Scanner sc=new Scanner(System.in);
    void print(){
        System.out.println("enter 5 values:");
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        int temp;
       for(int i=0;i<5;i++){
        for(int j=i+1;j<5;j++){
            if(a[i]>a[j]){
                temp=a[i];
                a[i]=a[j];
                a[j]=temp;
            }
        }
       }
         System.out.println("third smallest value is:"+a[2]);
    }
}
class P17{
    public static void main(String args[]){
        thirdsmallest obj=new thirdsmallest();
        obj.print();
    }
}