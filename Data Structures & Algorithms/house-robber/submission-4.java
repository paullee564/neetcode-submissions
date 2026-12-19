class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] max = new int[n];

        if(nums.length == 1){
            return nums[0];
        }
        max[0] = nums[0];
        max[1] = Math.max(nums[0], nums[1]);
        for(int i = 2; i < nums.length; i++){
            max[i] = Math.max(max[i - 1], nums[i] + max[i - 2]);
        }
        return max[n - 1];
        
    }
}
