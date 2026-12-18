class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        // int n = nums.length;
        // int[] res = new int[n-k+1];

        // Deque<Integer> deque = new ArrayDeque<>();
        // int index = 0;

        // for(int i = 0;i<n;i++){
        //     // remove element outside the window
        //     while(!deque.isEmpty() && deque.peekFirst() <= i-k){
        //         deque.pollFirst();
        //     }
        //     // remove smaller elements
        //     while(!deque.isEmpty()&& nums[deque.peekLast()] < nums[i]){
        //         deque.pollLast();
        //     }

        //     deque.offerLast(i);

        //     if(i >= k - 1){
        //         res[index++] = nums[deque.peekFirst()];
        //     }
        // }
        // return res;

        int n = nums.length;
        int[] res = new int[n-k+1];

        int index = 0;
        Deque<Integer> deque = new ArrayDeque<>();

        for(int i = 0;i<nums.length;i++){

            while(!deque.isEmpty() && deque.peekFirst() <= i-k){
                deque.pollFirst();
            }
            while(!deque.isEmpty()&&nums[deque.peekLast()] < nums[i]){
                deque.pollLast();
            }
            deque.offerLast(i);

            if(i >= k-1){
                res[index++] = nums[deque.peekFirst()];
            }
        }
        return res;
    }
}
