class Solution {
    public int jump(int[] nums) {
        int minreach = 0;
        int curr = 0;
        int jump = 0;
        

        for(int i = 0; i<nums.length-1; i++){
            minreach = Math.max(minreach , nums[i]+i);
        
       if(i==curr){
         jump++;
         curr= minreach;
       }
       }
       return jump;
        
    }
}