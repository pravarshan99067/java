class DecimalToHexadecimal {
    public static void main(String[] args) {
        int num = 254;
        String hex = "";

        while (num > 0) {
            int rem = num % 16;

            char ch = rem < 10 ? (char)(rem + 48) : (char)(rem + 55);

            hex = ch + hex;

            num = num / 16;
        }

        System.out.println(hex);
    }
}