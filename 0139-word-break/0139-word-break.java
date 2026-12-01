class Solution {
    private static final class Node {
        Node[] children = new Node[26];
        boolean isEnd;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        Node root = new Node();
        for (String word : wordDict) {
            Node cur = root;
            for (char c : word.toCharArray()) {
                int i = c - 'a';
                if (cur.children[i] == null) cur.children[i] = new Node();
                cur = cur.children[i];
            }
            cur.isEnd = true;
        }

        int n = s.length();
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[n + 1];
        queue.offer(0);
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
                    queue.offer(j + 1);
                }
            }
        }

        return false;
    }
}