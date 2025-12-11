package PrefixSum;

public class Equilibrium {
    public int equilibrium(int[] arr) {
        int n = arr.length;
        int[] PF = new int[n];
        int count = 0;

        // Build prefix sum
        PF[0] = arr[0];
        for (int i = 1; i < n; i++) {
            PF[i] = PF[i - 1] + arr[i];
        }

        // Check equilibrium indices
        for (int i = 0; i < n; i++) {
            int leftSum = 0;
            int rightSum = 0;

            if (i > 0) {
                leftSum = PF[i - 1];
            }

            rightSum = PF[n - 1] - PF[i];

            if (leftSum == rightSum) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr = {-3, 2, 4, -1};
        Equilibrium eq = new Equilibrium();
        System.out.println(eq.equilibrium(arr));  // Output should be 1
    }
}
