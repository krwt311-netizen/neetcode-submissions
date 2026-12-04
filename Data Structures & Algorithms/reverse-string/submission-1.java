class Solution {
    public void reverseString(char[] s) {
        char[] temp = new char[s.length];
        
        // 1. Copy elements from s into temp in reverse order
        for (int i = 0, j = s.length - 1; i < s.length; i++, j--) {
            temp[j] = s[i];
        }
        
        // 2. Copy the reversed elements back into s
        for (int k = 0; k < s.length; k++) {
            s[k] = temp[k];
        }
    }
}