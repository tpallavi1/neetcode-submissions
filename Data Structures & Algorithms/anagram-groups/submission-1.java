class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        boolean isAnagram = false;

        HashMap<String, List<String>> hm = new HashMap<>();

        List<List<String>> ans = new ArrayList<>();

        //adding anagrams to hashmap to identify easily 
        for(int i=0; i<strs.length; i++){
            String t = createUniqHash(strs[i]);

            if(hm.containsKey(t)){
                hm.get(t).add(strs[i]);
            }
            else{
                List<String> l = new ArrayList<>();
                l.add(strs[i]);
                hm.put(t,l);
            }
        }

        for(List<String> ls: hm.values()){
            ans.add(ls);
        }

        return ans;

    }

    public String createUniqHash(String s){

        int[] freq = new int[26];

        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }

        String temp = "";
        for(int i=0; i<26; i++){
            temp+=freq[i] + '#';
        }

        return temp;
    }

}
