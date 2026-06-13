class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int[] res = new int[2];
        Map<Integer, Integer> map = new HashMap<>();
        int i =0;     
        while(i <= nums.length-1){
            int searchEle = target - nums[i];
            if(map.containsKey(searchEle)){
                return new int[]{map.get(searchEle),i};
            }
            else{
                map.put(nums[i],i);
            }
            
            i++;
        } 

        return res;
 
    }
}
