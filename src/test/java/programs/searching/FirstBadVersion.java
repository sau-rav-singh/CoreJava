package programs.searching;

/**
 * LeetCode 278: First Bad Version
 * You are a product manager and currently leading a team to develop a new product.
 * Unfortunately, the latest version of your product fails the quality check.
 * Since each version is developed based on the previous version, all the versions after a bad version are also bad.
 * Suppose you have n versions [1, 2, ..., n] and you want to find out the first bad one.
 */
public class FirstBadVersion {
    
    private int firstBad;
    
    public FirstBadVersion(int bad) {
        this.firstBad = bad;
    }
    
    // Simulates the API isBadVersion(int version)
    private boolean isBadVersion(int version) {
        return version >= firstBad;
    }
    
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            
            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }

    public static void main(String[] args) {
        // Test with first bad version = 4
        FirstBadVersion api = new FirstBadVersion(4);
        System.out.println("First bad version for n=5: " + api.firstBadVersion(5)); // 4
        
        // Test with first bad version = 1
        FirstBadVersion api2 = new FirstBadVersion(1);
        System.out.println("First bad version for n=1: " + api2.firstBadVersion(1)); // 1
    }
}
