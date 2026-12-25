package Array;

import java.util.HashSet;

public class SetMismatch {
    public int[] SetMis(int[] nums){
        HashSet<Integer> set = new HashSet<>();
        int duplicate = -1;
        int missing = -1;

        //Find Duplicate
        for(int i = 0; i < nums.length; i++){
            if(set.contains(nums[i])){
                duplicate = nums[i];
            }else{
                set.add(nums[i]);
            }
        }

        //Find Missing
        for(int i = 1; i < nums.length; i++){
            if(!set.contains(i)){
                missing = i;
            }
        }
        return new int[]{duplicate, missing};
    }
}
