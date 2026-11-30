class Solution {
    public int maxDifference(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        int maxOddFreq = 0;
        int minEvenFreq = Integer.MAX_VALUE;
        for(int val : map.values()){
            if(val%2==0 ){
                if(val < minEvenFreq){
                    minEvenFreq = val;
                }
            }
            else{
                if(val > maxOddFreq){
                    maxOddFreq = val;
                }
            }
        }
        return maxOddFreq - minEvenFreq;
    }
}