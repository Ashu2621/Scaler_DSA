package CarryForword;

public class CountPairs {
    public int countPairs(char[] arr) {
//        Brute Force Approach
//        int count = 0;
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] == 'a' && arr[j] == 'g') {
//                    count++;
//                }
//            }
//        }
        int n = arr.length;
        int count = 0;
        int ans = 0;
        for (int i = n-1; i >=0; i--) {
            if (arr[i] == 'g') {
                count++;
            }
            if (arr[i] == 'a') {
                ans = ans+count;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        char[] arr = {'b','a','a','g','d'};
        CountPairs countPairs = new CountPairs();
        System.out.println(countPairs.countPairs(arr));
    }
}
