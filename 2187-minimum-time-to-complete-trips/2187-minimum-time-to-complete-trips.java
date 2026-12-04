class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long min = Integer.MAX_VALUE;

        for(int x: time){
            min = Math.min(min , x);
        }
        long low = 1;
        long high = totalTrips *min;
        while(low<high){
            long mid = low + (high-low)/2;

            long trips = 0;
            for(int x: time){
                trips += mid/x;

                if(trips>=totalTrips){
                    break;
                }
            }
            if(trips >= totalTrips){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        return low;
        
    }
}