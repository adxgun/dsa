class Solution {
    private static final class Node {
        Node[] children = new Node[26];
        boolean isEnd;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        Node root = new Node();
        for (String w : wordDict) {
            Node cur = root;
            for (int k = 0; k < w.length(); k++) {
                int c = w.charAt(k) - 'a';
                if (cur.children[c] == null) cur.children[c] = new Node();
                cur = cur.children[c];
            }
            cur.isEnd = true;
        }

        int n = s.length();
        boolean[] visited = new boolean[n + 1];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        visited[0] = true;

        while (!queue.isEmpty()) {
            int i = queue.poll();
            if (i == n) return true;
            Node cur = root;
            for (int j = i; j < n; j++) {
                cur = cur.children[s.charAt(j) - 'a'];
                if (cur == null) break;
                if (cur.isEnd && !visited[j + 1]) {
                    visited[j + 1] = true;
                    queue.add(j + 1);
                }
            }
        }
        return false;
    }
}