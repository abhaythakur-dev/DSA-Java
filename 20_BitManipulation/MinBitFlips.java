import java.util.Scanner;

public class MinBitFlips {

    public int minBitFlips(int start, int goal) {
        int xor = start ^ goal;
        int count = 0;
        while (xor > 0) {
            xor = xor & (xor - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start number = ");
        int start = sc.nextInt();

        System.out.print("Enter goal number = ");
        int goal = sc.nextInt();

        MinBitFlips sol = new MinBitFlips();
        int ans = sol.minBitFlips(start, goal);

        System.out.println("Minimum Bit Flips = " + ans);
        sc.close();
    }
}