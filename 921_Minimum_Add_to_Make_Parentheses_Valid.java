class Solution {
    public int minAddToMakeValid(String s) {
        char[] stack = new char[s.length()];
        int top = -1, i = 0;

        while(i < s.length()){
            if(s.charAt(i++) == '(')
                stack[++top] = '(';
            
            else{
                if(top > -1){
                    if(stack[top] == '(')
                        top--;
                    
                    else
                        stack[++top] = ')';
                }
                else
                    stack[++top] = ')';
            }
        }
        return top+1;
        
    }
}
