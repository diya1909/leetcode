class Solution {
    public boolean isVowel(char ch) {
        return ch=='a' || ch=='e' || ch=='i' ||
               ch=='o' || ch=='u';
    }

    public int maxVowels(String s, int k) {
        int maxVowel = 0;

        for(int i=0; i<k; i++) {
            if(isVowel(s.charAt(i))) maxVowel++;
        }

        int windowVowel = maxVowel;

        for(int i=k; i<s.length(); i++) {

            if(isVowel(s.charAt(i-k))) windowVowel--;
            if(isVowel(s.charAt(i))) windowVowel++;

            maxVowel = Math.max(maxVowel, windowVowel);

            if(maxVowel == k) return k;
        }

        return maxVowel;
    }
}