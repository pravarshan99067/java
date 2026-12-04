import java.util.Scanner;
class secondlargest{
    int[]a=new int[10];
    Scanner sc=new Scanner(System.in);
    void print(){
        System.out.println("enter 5 values:");
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        for(int i=0;i<5;i++){
            System.out.print(a[i]+"");
        }
        int largest=a[0];
        int secondLargest=a[0];
        for(int i=0;i<5;i++){
            if(a[i]>largest){
                secondLargest=largest;
                largest=a[i];
            }
            else if(a[i]>secondLargest && a[i]!=largest){
                secondLargest=a[i];
            }
        }
        System.out.println("second largest element in array is:"+secondLargest);
    }
}
class P16{
    public static void main(String args[]){
        secondlargest obj=new secondlargest();
        obj.print();
    }
}