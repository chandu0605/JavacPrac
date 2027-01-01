// First Bad version code 

class VersionControl {
    private int bad;

    void setBad(int bad) {
        this.bad = bad;
    }

    boolean isBadVersion(int version) {
        return version >= bad;
    }
}


public class Problem1 extends VersionControl{
    public int firstBadVersion(int n){
        
        int left = 1;
        int right = n;

        while(left < right){
            int mid = left + (right - left) /2;
            if(isBadVersion(mid)){
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        Problem1 obj = new Problem1();
        obj.setBad(5);
        System.out.println(obj.firstBadVersion(5));
    }
}