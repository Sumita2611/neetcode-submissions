class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        double[][] cars = new double[n][2];
        //step 1 : store position and arrival time
        for(int i = 0;i < n;i++){
            cars[i][0] = position[i];
            cars[i][1] = (double)(target-position[i]) / speed[i];
        }
        //step 2 : sort by position
        Arrays.sort(cars , (a,b) -> Double.compare(b[0] , a[0]));
        //step 3 : count fleets
        int fleets = 0;
        double prevTime = 0;
        for(int i = 0;i < n;i++){
            double currTime = cars[i][1];
            if(currTime > prevTime){
                fleets++;
                prevTime = currTime;
            }
        }
        return fleets;
    }
}
