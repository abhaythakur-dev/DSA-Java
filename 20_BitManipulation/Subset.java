import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int m = (1 << n);
        HashSet<List<Integer>> set = new HashSet<>();
        for (int i = 0; i < m; i++) {
            List<Integer> a = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if (((i >> j) & 1) == 1) a.add(arr[j]);
            }
            set.add(a);
        }
        return new ArrayList<>(set);
    }
}

public class Subset {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] nums = {4, 4, 4, 1, 4};
        List<List<Integer>> result = sol.subsetsWithDup(nums);

        System.out.println(result);
        System.out.println("Total subsets = " + result.size());
    }
}