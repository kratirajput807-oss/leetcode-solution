class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int sum=0;
        sum = (n*(n+1))/2;
        int sum_nums = 0;
        for(int j=0;j<n;j++){
            sum_nums += nums[j];
        }
        return (sum-sum_nums);
    }
}