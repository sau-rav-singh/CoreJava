package programs.heaps;

import java.util.PriorityQueue;

/**
 * LeetCode 973: K Closest Points to Origin
 * Given an array of points where points[i] = [xi, yi] represents a point on the X-Y plane
 * and an integer k, return the k closest points to the origin (0, 0).
 */
public class KClosestPointsToOrigin {
    
    public int[][] kClosest(int[][] points, int k) {
        // Max heap based on distance
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> {
            double distA = Math.sqrt(a[0] * a[0] + a[1] * a[1]);
            double distB = Math.sqrt(b[0] * b[0] + b[1] * b[1]);
            return Double.compare(distB, distA);
        });
        
        for (int[] point : points) {
            maxHeap.offer(point);
            
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        
        int[][] result = new int[k][2];
        int index = 0;
        while (!maxHeap.isEmpty()) {
            result[index++] = maxHeap.poll();
        }
        
        return result;
    }

    public static void main(String[] args) {
        KClosestPointsToOrigin solution = new KClosestPointsToOrigin();
        
        // Test case
        int[][] points = {{1, 3}, {-2, 2}};
        int[][] result = solution.kClosest(points, 1);
        System.out.println("Closest point: [" + result[0][0] + ", " + result[0][1] + "]"); // [-2, 2]
        
        int[][] points2 = {{3, 3}, {5, -1}, {-2, 4}};
        int[][] result2 = solution.kClosest(points2, 2);
        System.out.println("Two closest points:");
        for (int[] point : result2) {
            System.out.println("[" + point[0] + ", " + point[1] + "]");
        }
    }
}
