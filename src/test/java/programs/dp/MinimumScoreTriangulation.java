package programs.dp;

/**
 * LeetCode 1039: Minimum Score Triangulation of Polygon
 * You have a convex n-sided polygon where each vertex has an integer value.
 * You are given an integer array values where values[i] is the value of the ith vertex (0-indexed).
 * Return the minimum score of triangulation of the polygon.
 */
public class MinimumScoreTriangulation {

    public int minScoreTriangulation(int[] values) {
        if (values == null || values.length < 3) {
            return 0;
        }
        
        int n = values.length;
        int[][] dp = new int[n][n];
        
        for (int len = 2; len < n; len++) {
            for (int i = 0; i + len < n; i++) {
                int j = i + len;
                dp[i][j] = Integer.MAX_VALUE;
                
                for (int k = i + 1; k < j; k++) {
                    dp[i][j] = Math.min(dp[i][j], 
                        dp[i][k] + dp[k][j] + values[i] * values[k] * values[j]);
                }
            }
        }
        
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        MinimumScoreTriangulation solution = new MinimumScoreTriangulation();
        
        // Test cases
        System.out.println("Min score for [1,2,3]: " + 
            solution.minScoreTriangulation(new int[]{1, 2, 3})); // 6
        System.out.println("Min score for [3,7,4,5]: " + 
            solution.minScoreTriangulation(new int[]{3, 7, 4, 5})); // 144
        System.out.println("Min score for [1,3,1,4,1,5]: " + 
            solution.minScoreTriangulation(new int[]{1, 3, 1, 4, 1, 5})); // 13
    }
}
