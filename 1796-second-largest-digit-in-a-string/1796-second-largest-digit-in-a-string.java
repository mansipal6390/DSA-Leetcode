class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int nums = ch -'0';

                if(nums>max){
                    second = max;
                    max = nums;
                }else if(nums<max && nums>second){
                    second = nums;
                }
            }
        }
        return second;
        
    }
}