class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int count=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        if(map.size()<=k){
            return 0;
        }
        else{
            List<Map.Entry<Character,Integer>> list=new ArrayList<>(map.entrySet());
            list.sort(Map.Entry.comparingByValue());
            for(Map.Entry<Character,Integer> entry:list){
                if(map.size()<=k){
                    return count;
                }
                count+=entry.getValue();
                map.remove(entry.getKey());
            }
            return count;
        }
    }
}