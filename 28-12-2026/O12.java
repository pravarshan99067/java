class O12{
    public static void main(String[]args){
        int a=15;
        int b=8;
        int c=20;
        String result = b>a && c>a?"a is smaller":b>c?"c is smaller":"b is smaller";
        System.out.println(result);
    }
}