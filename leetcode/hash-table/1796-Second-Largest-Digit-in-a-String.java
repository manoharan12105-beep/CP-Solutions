class Solution {
    public int secondHighest(String s) {
        int[] digit = new int[10];
        
        for(char c : s.toCharArray()) {
            if(!(c >= 'a' && c <= 'z')) {
                digit[c - '0']++;
            }
        }

        int lar1 = -1;
        for(int i = 9; i > -1; i--) {

            if(digit[i] != 0) {

                if(lar1 == -1) {
                    lar1 = i;
                } else {
                    return i;
                }
            }
        }

        return -1;
    }
}