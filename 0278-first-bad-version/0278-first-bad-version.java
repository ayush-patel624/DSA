/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        if(isBadVersion(1)) return 1;
        if(isBadVersion(n) && !isBadVersion(n-1)) return n;

        int low=2;
        int high=n-1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(isBadVersion(mid) && !isBadVersion(mid-1)) return mid;
            if(isBadVersion(mid)) high=mid-1;
            else low=mid+1;
        }
        return -1;
    }
}