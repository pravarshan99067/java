
class P11 {

    // Convert rupees into paise
    static long toPaise(String rupees) {

        String[] parts = rupees.split("\\.");

        long whole = Long.parseLong(parts[0]);
        long decimal = 0;

        if (parts.length > 1) {
            String value = parts[1];

            if (value.length() == 1) {
                value = value + "0";
            }

            decimal = Long.parseLong(value);
        }

        return whole * 100 + decimal;
    }

    // Apply discount
    static long applyDiscount(long paise, int percent) {

        return (paise * (100 - percent) + 50) / 100;
    }

    // Add GST
    static long addGst(long paise, int rate) {

        return (paise * (100 + rate) + 50) / 100;
    }

    // Convert paise into rupees format
    static String format(long paise) {

        long rupees = paise / 100;
        long remaining = paise % 100;

        return String.format("Rs. %d.%02d", rupees, remaining);
    }

    public static void main(String[] args) {

        // Check 0.1 + 0.2
        long a = toPaise("0.1");
        long b = toPaise("0.2");

        System.out.println("0.1 + 0.2 = " + format(a + b));

        // Three items
        long item1 = toPaise("199.99");
        long item2 = toPaise("250.50");
        long item3 = toPaise("100.00");

        long total = item1 + item2 + item3;

        System.out.println("Original Bill: " + format(total));

        // Apply 12% discount
        total = applyDiscount(total, 12);

        System.out.println("After Discount: " + format(total));

        // Add 18% GST
        total = addGst(total, 18);

        System.out.println("Final Bill: " + format(total));
    }
}
