
class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int targetArrival = times[targetFriend][0];
        
        // Sort friends by their arrival time
        Arrays.sort(times, (a, b) -> Integer.compare(a[0], b[0]));
        
        // Min-heap to store currently available (freed) chairs
        PriorityQueue<Integer> availableChairs = new PriorityQueue<>();
        
        // Min-heap to store occupied chairs as [leavingTime, chairNumber]
        PriorityQueue<int[]> leavingQueue = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        
        int nextChair = 0; // Tracks the smallest brand-new chair number
        
        for (int[] time : times) {
            int arrival = time[0];
            int leaving = time[1];
            
            // Free up all chairs of friends who have left by the current arrival time
            while (!leavingQueue.isEmpty() && leavingQueue.peek()[0] <= arrival) {
                availableChairs.offer(leavingQueue.poll()[1]);
            }
            
            // Assign the smallest available chair, or a new chair if none are freed
            int currentChair;
            if (availableChairs.isEmpty()) {
                currentChair = nextChair++;
            } else {
                currentChair = availableChairs.poll();
            }
            
            // Since all arrival times are distinct, matching arrival identifies targetFriend
            if (arrival == targetArrival) {
                return currentChair;
            }
            
            // Mark this chair as occupied until the friend leaves
            leavingQueue.offer(new int[]{leaving, currentChair});
        }
        
        return -1;
    }
}