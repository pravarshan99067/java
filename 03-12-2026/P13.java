import java.util.Scanner;
class array{
    int[]a=new int[10];
    Scanner sc=new Scanner(System.in);
   
    void input(){
        System.out.println("enter 5 values:");
    for(int i=0;i<5;i++){
        
        a[i]=sc.nextInt();
        
    }
    
    for(int i=0;i<5;i++){
    
        System.out.println(a[i]+"");
    }

    }
}
class P13{
    public static void main(String args[]){
        array obj = new array();
        obj.input();
    }
}