class Solution {
    public int trap(int[] height) {
        int[] prefixMax=new int[height.length];
        int[] suffixMax=new int[height.length];
        int pm=-1;
        for(int i=0;i<height.length;i++){
            pm=Math.max(pm,height[i]);
            prefixMax[i]=pm;
        }
        int sm=-1;
        for(int i=height.length-1;i>=0;i--){
            sm=Math.max(sm,height[i]);
            suffixMax[i]=sm;
        }
        int total=0;
        for(int i=1;i<height.length-1;i++){
            int leftMax=prefixMax[i-1];
            int rightMax=suffixMax[i+1];
            if(leftMax>height[i] && rightMax>height[i]){
                total+=Math.min(leftMax,rightMax)-height[i];
            }
        }
        return total;
    }
}
