class Number {

    public static int digitCount(int n) {
        int c = 0;
        for (int t = n; t > 0; t = t / 10) {
            c++;
        }
        return c;
    }

    public static int digitSum(int n) {
        int digit = 0;
        int sum = 0;
        for (int t = n; t > 0; t = t / 10) {
            digit = t % 10;
            sum = sum + digit;
        }
        return sum;
    }

    public static int digitProduct(int n) {
        int digit = 0;
        int product = 1;
        for (int t = n; t > 0; t = t / 10) {
            digit = t % 10;
            product = product * digit;
        }
        return product;
    }
}
