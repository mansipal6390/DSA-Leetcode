class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int[] mer = nums.clone();

        long sum = 0;
        for(int x :mer){
            sum+=x;
        }
        if(sum ==k){
            return new int[0];
        }
        Arrays.sort(mer);
        long prefix = 0; 

        for(int i = 0; i<mer.length ;i++){
            prefix += mer[i];

            if(prefix ==k){
                int j = i+1;

                while(j<mer.length && mer[j] == mer[i]){
                    j++;
                }
                if(j<mer.length){
                    int temp = mer[i];
                    mer[i] = mer[j];
                    mer[j]= temp;
                    
                }else{
                    if(mer[0]==mer[mer.length-1]){
                        return new int [0];
                    }
                    int temp  = mer[0];
                mer[0] = mer[mer.length -1];
                mer[mer.length -1] = temp;
                }
                return mer;
            }
            
        }
        return mer;
        
    }
}