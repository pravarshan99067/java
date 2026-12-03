
class P10 {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    // Add permission
    static int grant(int current, int permission) {
        return current | permission;
    }

    // Remove permission
    static int revoke(int current, int permission) {
        return current & ~permission;
    }

    // Check permission
    static boolean has(int current, int permission) {
        return (current & permission) != 0;
    }

    // Change permission
    static int toggle(int current, int permission) {
        return current ^ permission;
    }

    // Display permission names
    static String describe(int current) {

        String result = "";

        if (has(current, ENTER)) {
            result += "ENTER";
        }

        if (has(current, LOCK)) {
            result += (result.isEmpty() ? "" : "|") + "LOCK";
        }

        if (has(current, GUEST)) {
            result += (result.isEmpty() ? "" : "|") + "GUEST";
        }

        if (has(current, FREEZE)) {
            result += (result.isEmpty() ? "" : "|") + "FREEZE";
        }

        if (result.isEmpty()) {
            return "NONE";
        }

        return result;
    }

    public static void main(String[] args) {

        int current = 0;

        current = grant(current, ENTER);
        System.out.println(describe(current));

        current = grant(current, GUEST);
        System.out.println(describe(current));

        current = toggle(current, LOCK);
        System.out.println(describe(current));

        current = revoke(current, ENTER);
        System.out.println(describe(current));
    }
}
