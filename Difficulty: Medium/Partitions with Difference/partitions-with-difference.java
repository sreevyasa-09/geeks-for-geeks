class Solution {
    public int countPartitions(int[] arr, int diff) {
        // code here
        int n = arr.length;
        int sum = 0;
        for(int num: arr) sum += num;
        if(Math.abs(diff) > sum) return 0;
        if((sum + diff)%2 != 0) return 0;
        
        int s1 = (sum+diff)/2;
        int t[][] = new int[n+1][s1+1];
        
        t[0][0] = 1;
        
        for(int i = 1; i <= n; i++){
            for(int j = 0; j <= s1; j++){
                if(arr[i-1] <= j){
                    t[i][j] = t[i-1][j] + t[i-1][j - arr[i-1]];
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][s1];
    }
}
