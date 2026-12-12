class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        int size=nums.length;
        return (long) nums[size-1] * nums[size-2] * 100000;
    }
}