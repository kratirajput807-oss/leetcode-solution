class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[2*n];
        int i=0;
        for(int index =0;index<n;index++){
            ans[i++] = nums[index];
            ans[i++] = nums[index + n];
        }
        return ans;
    }
}