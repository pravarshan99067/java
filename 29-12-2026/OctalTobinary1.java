class OctalTobinary1{
public static void main(String[]args){
int n=26;
int r;
String sub[] = {"000","001","010","011","100","101","110","111"};
String bin = "";
while(n>0)
{
r = n%10;
bin = sub[r] + bin;
n = n /10;
}
System.out.println(bin);
}
}