class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String , Integer> map = new HashMap<>();
        for(String curr : arr){
            map.put(curr , map.getOrDefault(curr , 0)+1);

        }
        for(String curr:arr){
            if(map.get(curr)==1){
                k--;
            
              if(k==0){
                return curr;
            }
            }
        }
     return "";

        
    }
}