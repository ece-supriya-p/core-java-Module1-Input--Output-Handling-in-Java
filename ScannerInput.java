import java.util.Scanner;

class ScannerInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();      // input integer
        String str = sc.next();   // input string (single word)

        System.out.println(a);
        System.out.println(str);
    }
}