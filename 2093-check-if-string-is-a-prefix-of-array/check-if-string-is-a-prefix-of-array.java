class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder st=new StringBuilder();
        for(int i=0;i<words.length;i++){
            st.append(words[i]);
            if(st.length()==s.length()&&st.toString().equals(s)){
                return true;
            }
            if(st.length()>=s.length()){
                return false;
            }
        }
        return false;
    }
}