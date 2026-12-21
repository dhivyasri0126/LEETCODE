class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        List<Integer> temp = new ArrayList<>();
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                temp.add(grid[i][j]);
            }
        }
        k %= m*n;
        reverse(temp,0,temp.size()-1);
        reverse(temp,0,k-1);
        reverse(temp,k,temp.size()-1);
        int idx =0;
        List<List<Integer>> res = new ArrayList<>();
        for(int i =0;i<m;i++){
            List<Integer> row = new ArrayList<>();
            for(int j=0;j<n;j++){
                row.add(temp.get(idx++));
            }
            res.add(row);
        }
        return res;
    }
    private void reverse(List<Integer> list,int l,int r){
        while(l<r){
            int temp = list.get(l);
            list.set(l,list.get(r));
            list.set(r,temp);
            l++;
            r--;
        }
    }
}