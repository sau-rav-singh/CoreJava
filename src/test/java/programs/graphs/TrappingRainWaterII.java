package programs.graphs;

import java.util.PriorityQueue;

/**
 * LeetCode 407: Trapping Rain Water II
 * Given an m x n integer matrix heightMap representing the height of each unit cell in a 2D elevation map,
 * return the volume of water it can trap after raining.
 */
public class TrappingRainWaterII {

    public int trapRainWater(int[][] heightMap) {
        if (heightMap == null || heightMap.length == 0 || heightMap[0].length == 0) {
            return 0;
        }
        
        int m = heightMap.length;
        int n = heightMap[0].length;
        
        if (m < 3 || n < 3) {
            return 0;
        }
        
        boolean[][] visited = new boolean[m][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        
        // Add border cells to priority queue
        for (int i = 0; i < m; i++) {
            pq.offer(new int[]{i, 0, heightMap[i][0]});
            pq.offer(new int[]{i, n - 1, heightMap[i][n - 1]});
            visited[i][0] = true;
            visited[i][n - 1] = true;
        }
        
        for (int j = 1; j < n - 1; j++) {
            pq.offer(new int[]{0, j, heightMap[0][j]});
            pq.offer(new int[]{m - 1, j, heightMap[m - 1][j]});
            visited[0][j] = true;
            visited[m - 1][j] = true;
        }
        
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int water = 0;
        int maxHeight = 0;
        
        while (!pq.isEmpty()) {
            int[] cell = pq.poll();
            maxHeight = Math.max(maxHeight, cell[2]);
            
            for (int[] dir : directions) {
                int newRow = cell[0] + dir[0];
                int newCol = cell[1] + dir[1];
                
                if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n && !visited[newRow][newCol]) {
                    visited[newRow][newCol] = true;
                    water += Math.max(0, maxHeight - heightMap[newRow][newCol]);
                    pq.offer(new int[]{newRow, newCol, heightMap[newRow][newCol]});
                }
            }
        }
        
        return water;
    }

    public static void main(String[] args) {
        TrappingRainWaterII solution = new TrappingRainWaterII();
        
        // Test case
        int[][] heightMap = {
            {1, 4, 3, 1, 3, 2},
            {3, 2, 1, 3, 2, 4},
            {2, 3, 3, 2, 3, 1}
        };
        System.out.println("Trapped rain water: " + solution.trapRainWater(heightMap)); // 4
    }
}
