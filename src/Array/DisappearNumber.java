//Approach(Index marking)
//1. find index  index = num - 1
//2. negative the corresponding num  nums[index] = -nums[index];
//3 if num is -ve,(num is appear) , if not it means num is missing

package Array;

import java.util.*;

public class DisappearNumber {
        public List<Integer> findDisappearedNumbers(int[] nums) {
            List<Integer> ans = new ArrayList<>();
            for(int i = 0; i < nums.length; i++){
                int index = Math.abs(nums[i]) - 1;
                nums[index] = -Math.abs(nums[index]);
            }
            for(int i = 0; i < nums.length; i++){
                if(nums[i] > 0){
                    ans.add(i + 1);
                }
            }
            return ans;
        }
}

