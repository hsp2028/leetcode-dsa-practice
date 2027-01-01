class Solution {
    public int[] shortestToChar(String s, char c) {
        // int n = s.length();
        // List<Integer> list = new ArrayList<>();
        // for(int i=0; i<n; i++){
        //     if(s.charAt(i)==c){
        //         list.add(i);
        //     }
        // }
        // int[] ans = new int[n];
        // Arrays.fill(ans, n);
        // for(int i=0; i<n; i++){
        //     for(int j=0; j<list.size(); j++){
        //         ans[i] = Math.min(Math.abs(i-list.get(j)), ans[i]);
        //     }
        // }
        // return ans;

        int n = s.length();
        int[] ans = new int[n];

        int prev = -n;
        for(int i=0; i<n; i++){
            if(s.charAt(i)==c){
                prev = i;
            }
            ans[i] = i-prev;
        }

        prev = 2*n;
        for(int i=n-1; i>=0; i--){
            if(s.charAt(i)==c){
                prev = i;
            }
            ans[i] = Math.min(ans[i], prev-i);
        }
        return ans;
    }
}