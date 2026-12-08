class Solution {
    public int thirdMax(int[] nums) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (seen.contains(num)) {
                continue;
            }
            seen.add(num);
            minHeap.offer(num);

            if (minHeap.size() > 3) {
                minHeap.poll();
            }
        }

        if (minHeap.size() < 3) {
            while (minHeap.size() > 1) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
}
