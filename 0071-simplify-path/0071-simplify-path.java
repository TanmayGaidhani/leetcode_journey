
import java.util.Stack;

class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();

        String[] components = path.split("/");

        for (String comp : components) {

            // Ignore empty components and current directory "."
            if (comp.isEmpty() || comp.equals(".")) {
                continue;
            }

            // Move to the parent directory
            if (comp.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                // Add a valid directory
                stack.push(comp);
            }
        }

        StringBuilder result = new StringBuilder();

        for (String dir : stack) {
            result.append("/").append(dir);
        }

        return result.length() == 0 ? "/" : result.toString();
    }
}
