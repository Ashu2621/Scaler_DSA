package IntroArray;

public class SumPair {
    public boolean sumPair(int[] arr,int k) {
        int n = arr.length;
        for(int i=0;i<n;i++) {
            for(int j=i+1;j<n;j++) {
                if(arr[i]+arr[j]==k) {
                    return true;
                }
            }
        }
        return false;

    }
    public static void main(String[] args) {
        int[] arr = {1,1,2,1,1,2};
        int k = 11;
        SumPair sp = new SumPair();
        System.out.println(sp.sumPair(arr,k));

    }
}
