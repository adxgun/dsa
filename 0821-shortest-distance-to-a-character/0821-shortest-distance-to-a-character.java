class Solution {
    public int[] shortestToChar(String s, char c) {
        List<Integer> positions = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) positions.add(i);
        }

        int[] answer = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            int min = Integer.MAX_VALUE;
            for (int p : positions) {
                min = Math.min(min, Math.abs(p - i));
            }
            answer[i] = min;
        }

        return answer;
    }
}