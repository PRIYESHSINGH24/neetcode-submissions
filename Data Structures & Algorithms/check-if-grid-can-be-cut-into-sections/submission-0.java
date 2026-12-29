
class Solution {
    public boolean checkValidCuts(int n, int[][] rectangles) {
        // Check vertical cuts (x-axis: start=0, end=2) or horizontal cuts (y-axis: start=1, end=3)
        return canCut(rectangles, 0, 2) || canCut(rectangles, 1, 3);
    }

    private boolean canCut(int[][] rectangles, int startIdx, int endIdx) {
        Arrays.sort(rectangles, (a, b) -> Integer.compare(a[startIdx], b[startIdx]));

        int cuts = 0;
        int maxEnd = rectangles[0][endIdx];

        for (int i = 1; i < rectangles.length; i++) {
            int start = rectangles[i][startIdx];
            int end = rectangles[i][endIdx];

            if (start >= maxEnd) {
                cuts++;
                if (cuts >= 2) {
                    return true;
                }
            }
            maxEnd = Math.max(maxEnd, end);
        }

        return false;
    }
}