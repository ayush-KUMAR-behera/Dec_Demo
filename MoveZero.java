import java.util.Arrays;

public class MoveZero {

    public static void main(String[] args) {
        int[] arr={1,0,3,4,0,5};
        int nonZeroIndex=0;
        System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[nonZeroIndex];
                arr[nonZeroIndex]=temp;
                nonZeroIndex++;
            }
        }

        System.out.println(Arrays.toString(arr));

    }
}