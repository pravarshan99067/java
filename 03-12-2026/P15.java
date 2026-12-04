import java.util.Scanner;
class add{
int[]a=new int[10];
Scanner sc=new Scanner(System.in);
void print(){
    System.out.println("enter 5 values:");
    for(int i=0;i<5;i++){
        a[i]=sc.nextInt();
}
int sum=0;
for(int i=0;i<5;i++){
    sum=sum+a[i];
}
System.out.println("sum of elements in array is:"+sum);
}
}
class P15{
    public static void main(String args[]){
        add obj=new add();
        obj.print();
    }
}