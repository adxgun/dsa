class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0, inserts = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') open++;
            else if (open > 0) open--;
            else inserts++;
        }

        return open + inserts;
    }
}