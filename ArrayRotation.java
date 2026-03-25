import java.util.Arrays;

public class ArrayRotation {
    public static void reverse(int [] nums,int left,int right){
        while(left<right){
            int temp = nums[left];
            nums[left]= nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
    int [] arr = {1,2,3,4,5,6,7};
    int n = arr.length;
    int k = 3;
    k = k % n;
    reverse(arr,0,n-1);
    reverse(arr,0,k-1);
    reverse(arr,k,n-1 );
    System.out.println("Rotated array: " + Arrays.toString(arr));
    }
}
