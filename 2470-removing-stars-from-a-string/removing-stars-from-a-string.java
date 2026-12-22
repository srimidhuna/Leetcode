class Solution {
    public String removeStars(String s) {
    Stack<Character> st = new Stack<>();
    for(int i=0;i<s.length();i++)
    {
        if(s.charAt(i)=='*'){
            if(st.isEmpty()){
                continue;
            }
            else{
                st.pop();
            }
        }
        else{
            st.push(s.charAt(i));
        }
    }    
    StringBuilder sb = new StringBuilder();
    for(char ch : st) {
        sb.append(ch);
    }
    String sr = sb.toString();
    return sr;
    }
}