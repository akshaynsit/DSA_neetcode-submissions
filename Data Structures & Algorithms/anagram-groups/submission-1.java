class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map1 = new HashMap<>();

        for(String s:strs){
            int [] charArr = new int[26];
            int n = s.length();
            for(int i=0;i<n;i++){
                charArr[s.charAt(i) -'a']++;
            }
            String key = Arrays.toString(charArr);
            map1.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map1.values());
    }
}
