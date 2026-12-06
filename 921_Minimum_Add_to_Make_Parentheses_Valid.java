class Solution {
    public int minAddToMakeValid(String s) {
        int a = 0, b = 0, i = 0;

        while(i < s.length()){
            if(s.charAt(i++) == '(')
                a++;
            
            else if(a > 0)
                a--;
            else
                b++;
        }
        return a+b;
    }
}
