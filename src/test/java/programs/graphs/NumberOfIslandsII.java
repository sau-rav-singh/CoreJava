package programs.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 305: Number of Islands II
 * You are given an empty 2D binary grid grid of size m x n. The grid is protected by a firewall,
 * so you cannot change the grid. You are also given k operations where you want to add a land cell.
 * Return the number of islands after each operation.
 */
public class NumberOfIslandsII {

    private int[] parent;
    private int[] rank;
    private int count;
    private int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public List<Integer> numIslands2(int m, int n, int[][] positions) {
        List<Integer> result = new ArrayList<>();
        
        if (positions == null || positions.length == 0) {
            return result;
        }
        
        parent = new int[m * n];
        rank = new int[m * n];
        count = 0;
        
        // Initialize parent array
        for (int i = 0; i < m * n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
        
        boolean[][] land = new boolean[m][n];
        
        for (int[] pos : positions) {
            int x = pos[0];
            int y = pos[1];
            
            if (land[x][y]) {
                result.add(count);
                continue;
            }
            
            land[x][y] = true;
            count++;
            int index = x * n + y;
            
            // Check 4 neighbors
            for (int[] dir : directions) {
                int nx = x + dir[0];
                int ny = y + dir[1];
                
                if (nx >= 0 && nx < m && ny >= 0 && ny < n && land[nx][ny]) {
                    int neighborIndex = nx * n + ny;
                    union(index, neighborIndex);
                }
            }
            
            result.add(count);
        }
        
        return result;
    }
    
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        
        if (rootX != rootY) {
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            count--;
        }
    }

    public static void main(String[] args) {
        NumberOfIslandsII solution = new NumberOfIslandsII();
        
        // Test case
        int m = 3, n = 3;
        int[][] positions = {{0, 0}, {0, 1}, {1, 2}, {2, 1}};
        System.out.println("Number of islands after each operation: " + 
            solution.numIslands2(m, n, positions)); // [1, 1, 2, 3]
    }
}
