class OctalToHex {
    public static void main(String[] args) {

        int n = 57;
        int decimal = 0;
        int place = 1;

        while (n > 0) {
            int rem = n % 10;
            decimal = decimal + rem * place;
            place = place * 8;
            n = n / 10;
        }

        String hex = "";

        while (decimal > 0) {
            int rem = decimal % 16;

            hex = (rem < 10)
                  ? (char)(rem + 48) + hex
                  : (char)(rem + 55) + hex;

            decimal = decimal / 16;
        }

        System.out.println(hex);
    }
}