class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashSet<Integer> hs = new HashSet<>();
        int l = 0;
        long sum = 0;
        long max = 0;

        for (int r = 0; r < nums.length; r++) {
            // Shrink from the left until nums[r] is no longer a duplicate
            while (hs.contains(nums[r])) {
                hs.remove(nums[l]);
                sum -= nums[l];
                l++;
            }

            // Add the current element to the window
            hs.add(nums[r]);
            sum += nums[r];

            // When window reaches size k, update max and slide left pointer
            if (r - l + 1 == k) {
                max = Math.max(max, sum);
                hs.remove(nums[l]);
                sum -= nums[l];
                l++;
            }
        }

        return max;
    }
}