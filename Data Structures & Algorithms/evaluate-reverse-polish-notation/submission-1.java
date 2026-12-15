class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> stk=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            if(tokens[i].equals("+")){
                int a=Integer.parseInt(stk.pop());
                int b=Integer.parseInt(stk.pop());
                stk.push(String.valueOf(a+b));
            }
            else if(tokens[i].equals("-")){   
                int a=Integer.parseInt(stk.pop());
                int b=Integer.parseInt(stk.pop());
                stk.push(String.valueOf(b-a));
            }
            else if(tokens[i].equals("*")){  
                int a=Integer.parseInt(stk.pop());
                int b=Integer.parseInt(stk.pop());
                stk.push(String.valueOf(a*b));
            }
            else if(tokens[i].equals("/")){   
                int a=Integer.parseInt(stk.pop());
                int b=Integer.parseInt(stk.pop());
                // if(a==0||b==0){
                //     stk.push(0);
                // }
                stk.push(String.valueOf(b/a));
            }
            else{
                stk.push(tokens[i]);
            }
        }
        return Integer.parseInt(stk.peek());
    }
}
