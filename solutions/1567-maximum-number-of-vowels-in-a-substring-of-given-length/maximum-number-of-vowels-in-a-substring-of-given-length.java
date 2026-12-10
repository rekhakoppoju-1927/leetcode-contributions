class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        int left = 0;
        int maxCount =0;
        for(int i=0;i<k;i++){
            char ch = s.charAt(i);
            if(isVowel(ch)){
                count++;
            }
        }
        maxCount = count;
        for (int right = k; right < s.length(); right++) {

            // Remove outgoing character
            if (isVowel(s.charAt(left))) {
                count--;
            }

            left++;

            // Add incoming character
            if (isVowel(s.charAt(right))) {
                count++;
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }

    public boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i'
            || ch == 'o' || ch == 'u';
    }
}