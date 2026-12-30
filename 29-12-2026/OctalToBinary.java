class OctalToBinary {
    public static void main(String[] args) {

        int n = 25;
        String binary = "";

        while (n > 0) {
            int rem = n % 10;
            String temp = "";

            for (int i = 0; i < 3; i++) {
                temp = (rem % 2) + temp;
                rem = rem / 2;
            }

            binary = temp + binary;
            n = n / 10;
        }

        System.out.println(binary);
    }
}