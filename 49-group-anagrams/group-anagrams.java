class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map=new HashMap<>();
        int n=strs.length;
        for(int i=0;i<n;i++){
            char[] s=strs[i].toCharArray();
            Arrays.sort(s);
            String s1=new String(s);
            if(!map.containsKey(s1)){
                map.put(s1,new ArrayList<>());
            }
            map.get(s1).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }

}