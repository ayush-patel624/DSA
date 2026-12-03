
class Solution {

    int findMax(int[] arr) {
        int res = 0;
        for(int i : arr) res = Math.max(res, i);
        return res;
    }

    public int characterReplacement(String s, int k) {
        int n = s.length();
        int res = 0;
        int low = 0, high = 0;

        int[] arr = new int[26];

        while(high < n) {
            arr[s.charAt(high)-'A']++;
            high++;

            int max = findMax(arr);
            int len = high-low;
            int rem = len-max;

            while(rem > k) {
                arr[s.charAt(low)-'A']--;
                low++;

                max = findMax(arr);
                len = high-low;
                rem = len-max;
            }

            res = Math.max(res, len);
        }

        return res;
    }
}
