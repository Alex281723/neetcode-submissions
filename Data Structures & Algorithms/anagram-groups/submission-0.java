class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> ans = new HashMap<>();
        for(int i = 0; i<strs.length;i++){
            char[] temp = strs[i].toCharArray();
            Arrays.sort(temp);
            String s = new String(temp);
            if(!ans.containsKey(s)){
                ans.put(s,new ArrayList<>());
            }
            ans.get(s).add(strs[i]);
        }
        return new ArrayList<>(ans.values());
    }
}
