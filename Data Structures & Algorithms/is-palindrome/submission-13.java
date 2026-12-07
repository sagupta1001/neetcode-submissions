class Solution {
    public boolean isPalindrome(String s) {
        int front = -1, back = s.length();

        while (front < back) {
            char fChar = ',', bChar = ',';
            // find next front
            while (front < s.length() - 1) {
                front++;
                fChar = s.charAt(front);
                if (Character.isLetterOrDigit(fChar)) break;
            }

            // find next back
            while (back > 0) {
                back--;
                bChar = s.charAt(back);
                if (Character.isLetterOrDigit(bChar)) break;
            }
            System.out.println(front + " " + back);
            if (front >= back) return true;
            // compare
            if (Character.toLowerCase(fChar) != Character.toLowerCase(bChar)) return false;
        }

        return true;
    }
}
