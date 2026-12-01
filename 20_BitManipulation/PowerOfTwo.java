import java.util.Scanner;
public class PowerOfTwo {
    public static void main(String[] args) {
        System.out.print("Enter a Number = ");
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long x = 1;
        System.out.println(x<<n);

        sc.close();
    }
}
