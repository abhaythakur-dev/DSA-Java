import java.util.Scanner;

class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            if (n % 2 == 1) {
                count++;
            }
            n /= 2;
        }
        return count;
    }
}

public class NumberOfOneBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();

        Solution s = new Solution();
        System.out.println("Set bits = " + s.hammingWeight(n));

        sc.close();
    }
}