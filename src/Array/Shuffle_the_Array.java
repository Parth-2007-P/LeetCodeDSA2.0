package Array;

public class Shuffle_the_Array {
    public int[] arrayShuffle(int[] nums, int n){
        int ans[] = new int[2 * n];
        for(int i = 0; i < n; i++){

            //for even indices
            ans[2 * i] = nums[i];

            //for odd indices
            ans[2 * i + 1] = nums[i + n];
        }
        return ans;
    }
}
