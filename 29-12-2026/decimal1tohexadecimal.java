class decimal1tohexadecimal{
public static void main(String args[]){
    int num=255;
    String hex = "";
    char ch[] = {'1','2','4','5','6','7','8','9','A','B','C','D','E','F'};
    while(num>0){
        int rem = num%16;
        ch = ch[rem];
        hex = ch+hex;
        num = num/16;
    }
    System.out.println(hex);
}
}