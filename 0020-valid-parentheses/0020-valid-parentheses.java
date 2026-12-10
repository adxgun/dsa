class Solution {
    public boolean isValid(String s) {
        Stack<Character> tracker = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') tracker.push(ch);
            else if (ch == ')' || ch == ']' || ch == '}') {
                if (tracker.isEmpty() || !isPair(tracker.pop(), ch)) return false;
            } else tracker.push(ch);
        }
        return tracker.isEmpty();
    }

    private boolean isPair(char open, char close) {
        return (
            (open == '(' && close == ')') || 
            (open == '[' && close == ']') || 
            (open == '{' && close == '}')
        );
    }
}