
import java.util.Scanner;
public class power_of_two_231 {
    public static boolean isPowerOfTwo(int n) {
        if (n < 1) {
            return false;
        }

        while (n % 2 == 0) {
            n /= 2;
        }
        return n == 1;
    }
    public static void main(String[] args) {
        System.out.println("Enter any number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print(isPowerOfTwo(n));
        sc.close();
    }

}
