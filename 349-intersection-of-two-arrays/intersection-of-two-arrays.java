class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return intersection(nums2, nums1);
        }
        Set<Integer> set = new HashSet<>();
        for (int num : nums1) {
            set.add(num);
        }
        int[] temp = new int[nums1.length];
        int idx = 0;
        for (int num : nums2) {
            if (set.remove(num)) {
                temp[idx++] = num;
            }
        }
        return Arrays.copyOf(temp, idx);
    }
}
