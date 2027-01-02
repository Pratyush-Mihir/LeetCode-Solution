class Solution {
    public int characterReplacement(String s, int k) {
        int low = 0;
        int n= s.length();
        int high = 0;
        int freq[] = new int[26];
        int res = 0;
        int maxFreq = 0;
        for(high=0;high<n;high++){
            int indx = s.charAt(high)-'A';
            freq[indx]++;
            maxFreq = Math.max(maxFreq, freq[indx]);
            while((high-low+1)-maxFreq>k){
                freq[s.charAt(low) - 'A']--;
                 low++;
                
            }
            res = Math.max(res,high-low+1);
        }
        return res;
    }
}