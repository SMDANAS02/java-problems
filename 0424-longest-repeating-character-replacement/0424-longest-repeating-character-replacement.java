class Solution {
    public int characterReplacement(String s, int k) {
        int i=0;
        int max=0;
        int maxfreq=0;
        int arr[]=new int[26];
        for(int j=0;j<s.length();j++){
            arr[s.charAt(j)-'A']++;
            maxfreq=Math.max(maxfreq,arr[s.charAt(j)-'A']);
            int window=j-i+1;
            int replace=window-maxfreq;
            if(replace >k){
                arr[s.charAt(i)-'A']--;
                i++; 
            }
            max=Math.max(max,j-i+1);
        }
        return max;
    }
}