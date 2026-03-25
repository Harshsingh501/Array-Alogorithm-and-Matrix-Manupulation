public class DutchNationalFlag {
    public static void sortColor(int [] nums){
        int low = 0;
        int mid = 0;
        int high = nums.length-1;

        while (mid<=high) {
            if(nums[mid] == 0){
                int temp = nums[low];
                nums[low]= nums[mid];
                nums[mid]= temp;
                low++;
                mid++;
            }
            else if(nums[mid] == 1){
                mid++;
            }
            else{
                int temp = nums[mid];
                nums[mid]=nums[high];
                nums[high]= temp;
                high--;
            }
        }
    }
    public static void main(String[] args) {
        int [] arr = {0,1,0,2,1,0,0,2,2,1,0};
        sortColor(arr);
        System.out.println("Sorted Array");
        for(int i : arr){
        System.out.print(i +"  ");
        }
    }
}