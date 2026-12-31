class Solution {
    public int minDifference(int arr[]) {
        // code here
        int n = arr.length;
        int sum = 0;
        for(int num: arr) sum += num;
        int target = sum/2;
        boolean t[][] = new boolean[n + 1][target + 1];
        
        for(int i = 0; i < n+1; i++){
            for(int j = 0; j < target + 1; j++){
                if(i == 0) t[i][j] = false;
                if(j == 0) t[i][j] = true;
            }
        }
        
        for(int i = 1; i < n+1; i++){
            for(int j = 1; j < target + 1; j++){
                if(arr[i-1] <= j){
                    t[i][j] = t[i-1][j] || t[i-1][j - arr[i-1]];
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        for(int j = target; j >= 0; j--){
            if(t[n][j])
            ans = Math.min(ans, Math.abs(sum - 2*j));
        }
        return ans;
    }
}
