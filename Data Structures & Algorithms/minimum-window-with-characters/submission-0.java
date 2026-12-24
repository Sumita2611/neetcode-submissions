class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(m > n){
            return "";
        }
        HashMap<Character,Integer> mp = new HashMap<>();
        for(char ch : t.toCharArray()){
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }
        int cnt = t.length();
        int i = 0,j = 0;
        int minSize = Integer.MAX_VALUE;
        int startInd = 0;
        while(j < n){
            char ch = s.charAt(j);
            if(mp.containsKey(ch) && mp.get(ch) > 0){
                cnt--;
            }
            mp.put(ch,mp.getOrDefault(ch,0)-1);

            while(cnt == 0){
                int currSize = j-i+1;
                if(minSize > currSize){
                    minSize = currSize;
                    startInd = i;
                }
                char startChar = s.charAt(i);
                mp.put(startChar,mp.getOrDefault(startChar,0)+1);
                if(mp.containsKey(startChar) && mp.get(startChar) > 0){
                    cnt++;
                }
                i++;
                }
                j++;
        }
        return minSize == Integer.MAX_VALUE ? "" : s.substring(startInd,startInd+minSize);
    }
}
