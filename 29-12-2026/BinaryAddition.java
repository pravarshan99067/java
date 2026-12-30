class BinaryAddition {
    public static void main(String[] args) {
        String a = "101";
        String b = "011";

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        String result = "";

        while (i >= 0 || j >= 0 || carry > 0) {
            int x = i >= 0 ? a.charAt(i) - '0' : 0;
            int y = j >= 0 ? b.charAt(j) - '0' : 0;

            int sum = x + y + carry;

            result = (sum % 2) + result;
            carry = sum / 2;

            i--;
            j--;
        }

        System.out.println(result);
    }
}