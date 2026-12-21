class Solution {
    public boolean closeStrings(String word1, String word2) {
        if(word1.length()!=word2.length()) return false;
        HashMap<Character,Integer> map=new HashMap<>();
        HashMap<Character,Integer> map1=new HashMap<>();
        for(int i=0;i<word1.length();i++){
            map.put(word1.charAt(i),map.getOrDefault(word1.charAt(i),0)+1);
        }
        for(int i=0;i<word2.length();i++){
            map1.put(word2.charAt(i),map1.getOrDefault(word2.charAt(i),0)+1);
        }
        if(map.size()!=map1.size()) return false;
        for(char c:map.keySet()){
            if(!map1.containsKey(c)) return false;
        }
        ArrayList<Integer> list1=new ArrayList<>(map.values());
        ArrayList<Integer> list2=new ArrayList<>(map1.values());
        Collections.sort(list1);
        Collections.sort(list2);
        return list1.equals(list2);
    }
}