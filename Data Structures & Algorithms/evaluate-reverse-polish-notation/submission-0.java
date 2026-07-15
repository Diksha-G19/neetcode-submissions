class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk = new Stack<>();
        int i =0;
        int ans =0;
        while(i<tokens.length){
            String ch = tokens[i];
            if(ch.equals("+")){
                int a = stk.pop();
                int b = stk.pop();
                ans = a+b;
                stk.push(ans);
            }
            else if(ch.equals("-")){
                int b = stk.pop();
                int a = stk.pop();
                ans = a-b;
                stk.push(ans);
            }
            else if(ch.equals("*")){
                int b = stk.pop();
                int a = stk.pop();
                ans = a*b;
                stk.push(ans);
            }
            else if(ch.equals("/")){
                int b = stk.pop();
                int a = stk.pop();
                ans = a/b;
                stk.push(ans);
            }
            else{
                stk.push(Integer.parseInt(ch));
            }
            i++;
        }
        return stk.pop();
    }
}
