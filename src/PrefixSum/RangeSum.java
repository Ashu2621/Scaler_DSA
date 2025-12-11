package PrefixSum;

public class RangeSum {
    public int[] rangeSum(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] pre = new int[n];
        pre[0] = nums[0];

        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] + nums[i];
        }

        int m = queries.length;
        int[] res = new int[m];

        for (int i = 0; i < m; i++) {
            int s = queries[i][0];
            int e = queries[i][1];

            if (s == 0)
                res[i] = pre[e];
            else
                res[i] = pre[e] - pre[s - 1];
        }

        return res;
    }

    public static void main(String[] args) {
        int[] arr = {-3, 6, 2, 4, 5, 2, 8, -9, 3, 1};
        int[][] query = {{4, 8}, {3, 7}, {1, 3}, {0, 4}, {7, 7}};
        RangeSum rs = new RangeSum();
        int[] res = rs.rangeSum(arr, query);

        for (int r : res) {
            System.out.print(r + " ");
        }
    }
}
