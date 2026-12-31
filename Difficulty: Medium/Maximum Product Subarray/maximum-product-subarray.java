class Solution {
    int maxProduct(int[] arr) {
        // code here
        int curmax = arr[0];
        int curmin = arr[0];
        int ans = arr[0];
        for(int i = 1; i < arr.length; i++){
            int num = arr[i];
            
            if(num < 0){
                int temp = curmax;
                curmax = curmin;
                curmin = temp;
            }
            curmax = Math.max(num, curmax * num);
            curmin = Math.min(num, curmin * num);
            ans = Math.max(ans, curmax);
        }
        return ans;
    }
}