package IntroArray;

public class ReverseArray {
    public int[] reverse(int[] arr) {
        int end = arr.length -1;
        int start = 0;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;

    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,6,5,4};
        ReverseArray r = new ReverseArray();
        r.reverse(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}
