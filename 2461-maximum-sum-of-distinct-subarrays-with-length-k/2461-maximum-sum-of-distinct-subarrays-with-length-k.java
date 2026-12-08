class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long ans = 0;
        long prefixSum = 0;
        int left = 0;
        int right = 0;
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        while(right < n){
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);
            prefixSum += nums[right];
            if(right - left + 1 == k){
                if(map.size() == k){
                    ans = Math.max(ans, prefixSum);
                }
                prefixSum -= nums[left];
                map.put(nums[left], map.get(nums[left]) - 1);
                if(map.get(nums[left]) == 0){
                    map.remove(nums[left]);
                }
                left++;
            }
            right++;
        }
        return ans;
    }
}