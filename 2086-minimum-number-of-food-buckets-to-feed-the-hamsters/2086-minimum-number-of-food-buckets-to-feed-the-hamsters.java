
class Solution {
    public int minimumBuckets(String x) {
        StringBuilder hamsters = new StringBuilder(x);
        int n = hamsters.length();
        int res = 0;

        if(n == 0) return 0;

        if(hamsters.charAt(0) == 'H') {
            if(n > 1 && hamsters.charAt(1) == '.') {
                hamsters.setCharAt(1, '1');
                res++;
            } else return -1;
        }

        if(hamsters.charAt(n-1) == 'H') {
            if(n > 1 && hamsters.charAt(n-2) == '.') {
                hamsters.setCharAt(n-2, '1');
                res++;
            }
            else if(n>1 && hamsters.charAt(n-2) == '1') return res;
            else return -1;
        }

        for(int i = 1; i < n-1; i++) {
            if(hamsters.charAt(i) == 'H') {
                if(hamsters.charAt(i-1) == '1' || hamsters.charAt(i+1) == '1')
                    continue;
                if(hamsters.charAt(i+1) == 'H' && hamsters.charAt(i-1) == 'H') return -1;   
                
                if(hamsters.charAt(i+1) == 'H') {
                    hamsters.setCharAt(i-1, '1');
                    res++;
                }else{
                    hamsters.setCharAt(i+1, '1');
                    res++;
                } 
            }
        }

        return res;
    }
}
