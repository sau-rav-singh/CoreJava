package programs.dp;

/**
 * LeetCode 1011: Capacity To Ship Packages Within D Days
 * A conveyor belt has packages that must be shipped from one port to another within D days.
 * Return the least weight capacity of the ship that will result in all the packages being shipped within D days.
 */
public class CapacityToShipPackages {

    public int shipWithinDays(int[] weights, int D) {
        if (weights == null || weights.length == 0 || D <= 0) {
            return 0;
        }
        
        int left = 0;
        int right = 0;
        
        for (int weight : weights) {
            left = Math.max(left, weight);
            right += weight;
        }
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            
            if (canShip(weights, D, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
    
    private boolean canShip(int[] weights, int D, int capacity) {
        int days = 1;
        int currentLoad = 0;
        
        for (int weight : weights) {
            if (currentLoad + weight > capacity) {
                days++;
                currentLoad = weight;
                if (days > D) {
                    return false;
                }
            } else {
                currentLoad += weight;
            }
        }
        
        return true;
    }

    public static void main(String[] args) {
        CapacityToShipPackages solution = new CapacityToShipPackages();
        
        // Test cases
        System.out.println("Min capacity for [1,2,3,4,5,6,7,8,9,10], D=5: " + 
            solution.shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5)); // 15
        System.out.println("Min capacity for [3,2,2,4,1,4], D=3: " + 
            solution.shipWithinDays(new int[]{3, 2, 2, 4, 1, 4}, 3)); // 6
    }
}
