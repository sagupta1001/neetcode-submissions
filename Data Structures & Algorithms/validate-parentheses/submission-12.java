class Solution {

    private boolean isOpenParen(char p) {
        return p == '(' || p == '{' || p == '[';
    }

    private boolean isCloseParen(char p) {
        return p == ')' || p == '}' || p == ']';
    }

    private boolean matchParen(char open, char close) {
        return (open == '(' && close == ')') || (open == '{' && close == '}')
            || (open == '[' && close == ']');
    }

    public boolean isValid(String s) {
        // when we encounter an open we push to a stack
        // when we encounter a close we pop from stack and check if it matches
        // if no match then false
        // if at end then true

        Stack<Character> paren = new Stack<>();

        for (char p : s.toCharArray()) {
            if (isOpenParen(p)) {
                paren.push(p);
            } else if (isCloseParen(p)) {
                if (paren.size() > 0) {
                    Character top = paren.pop();
                    if (!matchParen(top, p)) return false;
                } else {
                    return false;
                }
            }
        }

        return paren.size() == 0;
    }
}
