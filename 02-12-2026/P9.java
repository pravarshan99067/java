
class student {

    private int rollNo = 101;
    String name = "Pravarshan";
    public double mark = 95.5;

    private void displayRollNo() {
        System.out.println("Roll No: " + rollNo);
    }

    void displayName() {
        System.out.println("Name: " + name);
    }

    public void displayMark() {
        System.out.println("Mark: " + mark);
    }

    public void showPrivate() {
        displayRollNo();
    }

}
class P9 {
    public static void main(String[] args) {

        student s = new student();

        s.showPrivate();
        s.displayName();
        s.displayMark();
    }
}

