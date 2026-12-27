
class MyCalendarTwo {
    private final List<int[]> bookings;
    private final List<int[]> overlaps;

    public MyCalendarTwo() {
        bookings = new ArrayList<>();
        overlaps = new ArrayList<>();
    }

    public boolean book(int startTime, int endTime) {
        // 1. Check if the new event causes a triple booking
        for (int[] o : overlaps) {
            if (Math.max(o[0], startTime) < Math.min(o[1], endTime)) {
                return false;
            }
        }

        // 2. Record any new double bookings with existing events
        for (int[] b : bookings) {
            int overlapStart = Math.max(b[0], startTime);
            int overlapEnd = Math.min(b[1], endTime);
            if (overlapStart < overlapEnd) {
                overlaps.add(new int[]{overlapStart, overlapEnd});
            }
        }

        // 3. Add the event to bookings
        bookings.add(new int[]{startTime, endTime});
        return true;
    }
}