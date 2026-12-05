class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int i=0;
        while(i<nums.length){
            if(i!=nums[i]){
                break;
            }
            i++;
        }
        return i;
        // for(int i=0;i<nums.length;i++){
        //     if(i!=nums[i]){
        //         return i;
        //     }
        // }
        
    }
}
