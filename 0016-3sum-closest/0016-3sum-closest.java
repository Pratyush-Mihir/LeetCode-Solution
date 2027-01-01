class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int max_diff = Integer.MAX_VALUE;
        int closest_sum = 0;
        for (int i = 0; i<n-2 ;i++){
            int left = i+1;
            int right = n-1;
            while(right>left){
                int sum = nums[i]+ nums[left]+nums[right];
                int diff = Math.abs(sum-target);
                if(diff<max_diff){
                    max_diff = diff;
                    closest_sum = sum;
                }
                if (target == sum){
                    return sum;
                }else if(target>sum){
                    left++;
                }else{
                    right--;
                }
            }
        }
          return closest_sum;
    }
}