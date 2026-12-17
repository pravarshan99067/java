class S3 {

    static int mark;

    static {
        mark = 90;
        System.out.println("Static Block Executed");
    }

    public static void main(String[] args) {
        System.out.println("Mark: " + mark);
    }
}