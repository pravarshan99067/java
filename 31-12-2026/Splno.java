
class Splno {
    public static void main(String[] args) {

        int sum, rem, count = 0;

        for(int i = 1; i <= 1000; i++) {

            int n = i;
            sum = 0;

            while(n > 0) {
                rem = n % 10;
                sum = sum + rem;
                n = n / 10;
            }

            if(sum % 5 != 0)
                continue;

            System.out.println(i);
            count++;

            if(count == 5)
                break;
        }
    }
}
