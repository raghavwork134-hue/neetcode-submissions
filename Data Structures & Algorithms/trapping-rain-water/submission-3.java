class Solution {
    public int trap(int[] height) {
        
        // int n = height.length;
        // int[] leftMax = new int[n];
        // int[] rightMax = new int[n];

        // leftMax[0] = height[0];
        // for(int i = 1;i<n;i++){
        //     leftMax[i] = Math.max(leftMax[i-1],height[i]);
        // }

        // rightMax[n-1] = height[n-1];
        // for(int i = n-2;i>=0;i--){
        //     rightMax[i] = Math.max(rightMax[i+1],height[i]);
        // }

        // int trappedwater = 0;

        // for(int i = 0;i<n;i++){
        //     int waterlevel = Math.min(leftMax[i],rightMax[i]);

        //     trappedwater += waterlevel - height[i];
        // }
        // return trappedwater;


                                //
        // int left = 0;
        // int right = height.length-1;
        // int leftMax = height[left];
        // int rightMax = height[right];
        // int res = 0;

        // while(left < right){
        //     if(leftMax < rightMax){
        //         left++;
        //         leftMax = Math.max(leftMax,height[left]);
        //         res += leftMax - height[left];
        //     }
        //     else{
        //         right--;
        //         rightMax = Math.max(rightMax,height[right]);
        //         res += rightMax - height[right];
        //     }
        // }
        // return res;

        int n = height.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = height[0];
        for(int i = 1;i<n;i++){
            left[i] = Math.max(left[i-1],height[i]);
        }

        right[n-1] = height[n-1];
        for(int i = n-2;i>=0;i--){
            right[i] = Math.max(right[i+1],height[i]);
        }

        int trappedWater = 0;
        for(int i = 0;i<n;i++){
            int waterlevel = Math.min(left[i],right[i]);
            trappedWater += waterlevel - height[i];
        }
        return trappedWater;
    
    
    }
}
