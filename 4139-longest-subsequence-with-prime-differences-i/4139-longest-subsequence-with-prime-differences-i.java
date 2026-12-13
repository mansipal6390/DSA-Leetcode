class Solution {
    public int longestGoodSubsequence(int[] nums) {
        if(nums.length%2==0){
            return nums.length/2;
        }else{
            return (nums.length/2)+1;
        }
        
    }
}