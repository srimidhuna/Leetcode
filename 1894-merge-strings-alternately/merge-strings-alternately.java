class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder s=new StringBuilder();
        int l1=word1.length();
        int l2=word2.length();
        int max=Math.max(l1,l2);
        for(int i=0;i<max;i++)
        {
            if(i<l1)
            {
                s.append(word1.charAt(i));
            }
            if(i<l2)
            {
                s.append(word2.charAt(i));
            }
        }
        return s.toString();
    }
}