class Solution {
    public int trap(int[] height) {
        int n = height.length ;  // 6;
        int leftB [] = new int[n ];
        int rightB [] = new int[n ];
        
        int left = height[0];
        int right = height[n-1];
        int i = 1;
       while( i < n){
            if(height[i] > left){
                leftB[i] = height[i];
                left = leftB[i];
            }
            else{
                leftB[i] = left;
            }
            i++;
        }
   

        int j = n-2; 
        while(j >= 0){
            if(height[j] > right){
                rightB[j] = height[j];
                right = rightB[j];
            }
            else{
                rightB[j] =right;
            }
            j--;
        }

        int ans = 0;
        for(int k = 0; k< n; k++){
            if(leftB[k] == 0 || rightB[k] == 0){
                continue;
            }
            else ans += Math.min(leftB[k], rightB[k]) - height[k];
        }

        return ans;
    }
}