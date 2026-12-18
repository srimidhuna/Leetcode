class Solution {
    public int maxVowels(String s, int k) {
        int n=s.length();
        int max=0;
        int v=0;
        for(int i=0;i<k;i++)
        {
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                v+=1;
            }
        }
        max=v;
        for(int i=k;i<n;i++)
        {
            if(s.charAt(i-k)=='a'||s.charAt(i-k)=='e'||s.charAt(i-k)=='i'||s.charAt(i-k)=='o'||s.charAt(i-k)=='u'){
                v-=1;
            }
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                v+=1;
            }
            if(v>max){
                max=v;
            }

        }
        return max;
    }
}