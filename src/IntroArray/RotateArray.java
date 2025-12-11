package IntroArray;

public class RotateArray {
    public int[] rotate(int[] arr, int s,int e) {
        while (s < e) {
            int temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;
            s++;
            e--;
        }
        return arr;

    }
    public static void main(String[] args) {
        RotateArray ra = new RotateArray();
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int k = 4;
        k = k%arr.length-1;
        ra.rotate(arr,0,arr.length-1);
      ra.rotate(arr,0,k);
       ra.rotate(arr,k+1,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }


    }
}
