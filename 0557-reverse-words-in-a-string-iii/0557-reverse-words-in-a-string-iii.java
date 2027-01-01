class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        int i = 0;
        char[] str = s.toCharArray();
        while(i<n){
            int j = i;
            while(j<n && str[j]!=' '){
                j++;
            }
            reverse(str, i, j-1);
            i = j+1;
        }
        StringBuilder sb = new StringBuilder();
        for(int k=0; k<n; k++){
            sb.append(str[k]);
        }
        return sb.toString();
    }
    public void reverse(char[] s, int i, int j){
        while(i<j){
            char temp = s[i];
            s[i] = s[j];
            s[j] = temp;
            i++;
            j--;
        }
    }
}