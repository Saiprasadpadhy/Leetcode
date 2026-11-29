class Solution {
    public int trap(int[] height) {
        int strt = 0;
        int end = height.length - 1;
        int water = 0;
        int strt_max = 0;
        int end_max = 0;

        while(strt < end){
            strt_max = Math.max(strt_max , height[strt]);
            end_max = Math.max(end_max , height[end]);

            if(strt_max < end_max){
                water += strt_max - height[strt];
                strt++;
            }else{
                water += end_max - height[end];
                end--;
            }

        }
        return water;
    }
}