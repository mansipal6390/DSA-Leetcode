class Solution {
    class Pair{
        int plant;
        int grow;
        Pair(int plant , int grow){
            this.plant = plant;
            this.grow = grow;
        }
    }
    public int earliestFullBloom(int[] plantTime, int[] growTime) {
        int n = plantTime.length;
        Pair[] arr = new Pair[n];

        for(int i =0; i<n; i++){
            arr[i] = new Pair(plantTime[i] , growTime[i]);
        }

        Arrays.sort(arr , (a,  b)->b.grow -a.grow);
        int platingdays = 0;
        int ans = 0;
        for(Pair p : arr){
            platingdays +=p.plant;
            ans = Math.max(ans , platingdays +p.grow);
        }

        return ans;

        
    }
}