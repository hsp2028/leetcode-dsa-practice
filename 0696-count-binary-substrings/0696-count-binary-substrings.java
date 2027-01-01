class Solution {
    public int countBinarySubstrings(String s) {
        int n = s.length();
        int i = 0;
        int ans = 0;
        int prev = 0;
        while(i<n){
            int j = i;
            while(j<n && s.charAt(i)==s.charAt(j)){
                j++;
            }
            int curr = j-i;
            ans += Math.min(prev, curr);
            prev = curr;
            i = j;
        }
        return ans;
    }
}