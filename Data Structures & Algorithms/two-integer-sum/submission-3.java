class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int[] res = new int[2];
        int i =0;
        // for(int i=0; i<nums.length-1; i++){
        while(i < nums.length-1){
            int searchEle = target - nums[i];
            for(int j=i+1; j<=nums.length-1; j++){
                if(nums[j]== searchEle){
                    res[0] = i;
                    res[1] = j;
                    return res;
                }
            }
            i++;
        } 
        // }

        return res;
 
    }
}
