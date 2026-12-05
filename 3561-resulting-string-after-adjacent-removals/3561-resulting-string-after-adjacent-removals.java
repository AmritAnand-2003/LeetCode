class Solution {
    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            if(stack.isEmpty()) {
                stack.push(s.charAt(i));
            }
            else {
                char a = stack.peek();
                char b = s.charAt(i);
                int diff = Math.abs(a - b);
                boolean isAdjacent = (diff == 1 || diff == 25);
                if(isAdjacent) {
                    stack.pop();
                }
                else {
                    stack.push(b);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.removeLast());
        }
        String result = sb.toString();
        return result;
    }
}