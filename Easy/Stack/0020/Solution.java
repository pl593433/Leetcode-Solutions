import java.util.Stack;

public class Solution {
  
    public boolean isValid(String s) {
        // Initialize a stack to keep track of opening brackets
        Stack<Character> st = new Stack<>();
        
        // Flag to track if the string remains valid during traversal
        boolean valid = true;
        
        // Iterate through each character in the input string
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            // If the current character is an opening bracket, push it onto the stack
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                // If it's a closing bracket, check if the stack is empty
                // An empty stack means there is no matching opening bracket
                if (st.isEmpty()) {
                    valid = false;
                    break;
                }
                
                // Pop the most recent opening bracket from the top of the stack
                char top = st.pop();
                
                // Verify if the popped opening bracket matches the current closing bracket
                if ((ch == '}' && top != '{') || 
                    (ch == ')' && top != '(') || 
                    (ch == ']' && top != '[')) {
                    valid = false;
                    break;
                }
            }
        }
        
        // After checking all characters, the stack must be empty for the string to be valid.
        // If elements remain in the stack, it means some opening brackets were never closed.
        if (st.isEmpty()) {
            return valid;
        } else {
            valid = false;
            return valid;
        }
    }


    public static void main(String[] args) {
        Solution solution = new Solution();
        
        System.out.println("Test 1 '()[]{}': " + solution.isValid("()[]{}")); // true
        System.out.println("Test 2 '(]': " + solution.isValid("(]"));         //  false
        System.out.println("Test 3 '([)]': " + solution.isValid("([)]"));     //  false
        System.out.println("Test 4 '{[]}': " + solution.isValid("{[]}"));     //  true
    }
}
