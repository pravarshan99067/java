class O10{
    public static void main(String[]args){
        int a=45;
        int b=78;
        int c=32;
        String result = a>b && a>c?"a is greater":b>c?"b is greater":"c is greater";
        System.out.println(result);
    }
}