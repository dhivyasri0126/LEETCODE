class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] min = new int[m];
        int[] max = new int[n];
       
        for (int i = 0; i < m; i++) {
            int mi = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                mi = Math.min(mi, matrix[i][j]);
            }
            min[i] = mi;
        }
        
        for (int i = 0; i < n; i++) {
            int ma = Integer.MIN_VALUE;
            for (int j = 0; j < m; j++) {
                ma = Math.max(ma, matrix[j][i]);
            }
            max[i] = ma;
        }
        
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (min[i] == max[j]) {
                    res.add(min[i]);
                }
            }
        }
        
        return res;
    }
}
