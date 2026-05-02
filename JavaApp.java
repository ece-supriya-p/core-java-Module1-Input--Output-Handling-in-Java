import java.util.Scanner;
class JavaApp {
    public static void execution() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter integer type number:");
        int n = scanner.nextInt();

        int digitCount = Number.digitCount(n);
        System.out.println("Digit Count of " + n + " is: " + digitCount);

        int digitSum = Number.digitSum(n);
        System.out.println("Digit Sum of " + n + " is: " + digitSum);

        int digitProduct = Number.digitProduct(n);
        System.out.println("Digit Product of " + n + " is: " + digitProduct);
    }
}
