public class LongestValidParentheses {
    public int longestValidParentheses(String s) {
        int maxLen = 0;
        
        //Left to Right pass
        int left = 0, right = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }
            
            if (left == right) {
                maxLen = Math.max(maxLen, 2 * right);
            } else if (right > left) {
                // invalid, reset counters
                left = 0;
                right = 0;
            }
        }
        
        //Right to Left pass
        left = 0;
        right = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }
            
            if (left == right) {
                maxLen = Math.max(maxLen, 2 * left);
            } else if (left > right) {
                left = 0;
                right = 0;
            }
        }
        
        return maxLen;
    }
    
    public static void main(String[] args) {
        LongestValidParentheses solution = new LongestValidParentheses();
        System.out.println(solution.longestValidParentheses("(()"));     
        System.out.println(solution.longestValidParentheses(")()())"));  
        System.out.println(solution.longestValidParentheses(""));        
    }
}
