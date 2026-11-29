import java.util.Scanner;

public class SingleNumber {

    public int singleNumber(int[] arr) {
        int xor = 0;
        for (int ele : arr) {
            xor = xor ^ ele;
        }
        return xor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array = ");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.print("Enter the elements of the array = ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        SingleNumber sol = new SingleNumber();
        int ans = sol.singleNumber(nums);

        System.out.println("Single Number = " + ans);
        sc.close();
    }
}