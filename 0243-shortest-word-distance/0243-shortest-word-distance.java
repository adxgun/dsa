class Solution {
    public int shortestDistance(String[] wordsDict, String word1, String word2) {
        int n = wordsDict.length, left = -1, right = -1, best = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            String w = wordsDict[i];
            if (w.equals(word1)) left = i;
            if (w.equals(word2)) right = i;

            if (left != -1 && right != -1) {
                best = Math.min(best, Math.abs(right - left));
            }
        }

        return best;
    }
}