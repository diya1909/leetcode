class Solution {
    public boolean isDistinct(HashMap<Integer, Integer> map, int k) {
        return map.size() == k;
    }
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        long maxSum = 0;
        long windowSum = 0;
        for(int i = 0; i < k; i++) {
            windowSum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        if(isDistinct(map, k)) {
            maxSum = windowSum;
        }
        for(int i = k; i < nums.length; i++) {
            int outgoing = nums[i-k];
            windowSum -= outgoing;
            map.put(outgoing, map.get(outgoing) - 1);
            if(map.get(outgoing) == 0) {
                map.remove(outgoing);
            }
            int incoming = nums[i];
            windowSum += incoming;
            map.put(incoming, map.getOrDefault(incoming, 0) + 1);
            if(isDistinct(map, k)) {
                maxSum = Math.max(maxSum, windowSum);
            }
        }
        return maxSum;
    }
}