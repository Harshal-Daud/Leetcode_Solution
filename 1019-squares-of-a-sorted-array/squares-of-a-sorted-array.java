class Solution {
    public int[] sortedSquares(int[] nums) {
        int left=0;
        int right=nums.length-1;


        int result[] = new int[right+1];
        int idx = right;

        while(left<=right){

            if(Math.abs(nums[left])<Math.abs(nums[right])){
                result[idx] = nums[right] * nums[right];
                right--;
            }
            else{
                result[idx] = nums[left] * nums[left];
                left++;
            }
            idx--;
        }
        return result;
    }
}