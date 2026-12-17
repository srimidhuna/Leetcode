class Solution {
    public String reverseVowels(String s) {
        int n=s.length();
        StringBuilder st=new StringBuilder();
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'||s.charAt(i)=='A'||s.charAt(i)=='E'||s.charAt(i)=='I'||s.charAt(i)=='O'||s.charAt(i)=='U'){
                st.append(s.charAt(i));
            }
        }
        int l=st.length();
        StringBuilder f=new StringBuilder();
        for(int i=0;i<n;i++)
        {
             if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'||s.charAt(i)=='A'||s.charAt(i)=='E'||s.charAt(i)=='I'||s.charAt(i)=='O'||s.charAt(i)=='U'){
                f.append(st.charAt(l-1));
                l--;
             }
             else{
                f.append(s.charAt(i));
             }

        }
        return f.toString();
    }
}