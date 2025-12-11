package IntroArray;

public class CountGreater {
    public int countGreater(int[] arr){
        int count=0;
        int n = arr.length;
        int max = arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        for (int i=0;i<n;i++){
            if(arr[i]==max){
                count++;
            }
        }
        return n-count;
    }

    public static void main(String[] args) {
        int[] arr = {1,1,2,1,1,2};

        CountGreater cg = new CountGreater();
        System.out.println(cg.countGreater(arr));


    }
}
