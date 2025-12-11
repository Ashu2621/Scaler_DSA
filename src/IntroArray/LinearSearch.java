package IntroArray;

public class LinearSearch {
    public  int search(int[] arr, int key) {
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        LinearSearch obj = new LinearSearch();
        int[] arr = {4,4,4,4,4};
        int k = 4;
        System.out.println(obj.search(arr,k));
    }
}
