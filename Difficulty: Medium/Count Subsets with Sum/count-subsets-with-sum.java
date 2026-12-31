class Solution {
    static int perfectSum(int[] arr, int target) {
        // code here
        int n = arr.length;
        int t[] = new int[target + 1];
        t[0] = 1;
        for(int num: arr){
        for(int j = target; j >= num; j--){
            t[j] += t[j - num];
        }
        }
        return t[target];
    }
}