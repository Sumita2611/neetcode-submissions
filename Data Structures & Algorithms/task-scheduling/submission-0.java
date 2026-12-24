class Solution {
    public int leastInterval(char[] tasks, int n) {
        //store frequency
        int[] freq = new int[26];
        for(char ch : tasks){
            freq[ch - 'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        //add all the frequencies to pq
        for(int i : freq){
            if(i > 0){
                pq.add(i);
            }
        }
        int ans = 0;

        while(!pq.isEmpty()){
            List<Integer> temp = new ArrayList<>();
            for(int i = 1;i <= n+1;i++){
                if(!pq.isEmpty()){
                    int curr = pq.poll();
                    curr--;
                    temp.add(curr);
                }
            }
            //adding back to pq
            for(int x : temp){
                if(x > 0){
                    pq.offer(x);
                }
            }
            if(pq.isEmpty()){
                ans += temp.size();
            }
            else{
                ans += n+1;
            }
        }
        return ans;
    }
}
