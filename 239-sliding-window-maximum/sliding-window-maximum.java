class Solution {

    class Pair {
        int val;
        int idx;

        Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }
    }

    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] ans = new int[n - k + 1];

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.val, a.val)
        );

        // Insert first window
        for (int i = 0; i < k; i++) {
            pq.add(new Pair(nums[i], i));
        }

        ans[0] = pq.peek().val;

        // Slide the window
        for (int i = k; i < n; i++) {

            pq.add(new Pair(nums[i], i));

            // Current window starts at i-k+1
            int start = i - k + 1;

            // Remove expired elements from heap top
            while (!pq.isEmpty() && pq.peek().idx < start) {
                pq.poll();
            }

            ans[start] = pq.peek().val;
        }

        return ans;
    }
}