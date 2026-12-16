class Solution {
    public int maxArea(int[] height) {
        int area = 0;
        int l =0;
        int r = height.length-1;
        while(l<=r){
            int h = Math.min(height[l],height[r]);
            int w = r-l;
            area = Math.max(area,w*h);
            if(height[l]>height[r]){
                r--;
            }else{
                l++;
            }
        }
        return area;
    }
}