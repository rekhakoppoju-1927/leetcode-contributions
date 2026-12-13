class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        HashSet<String> set = new HashSet<>();
        HashSet<String> result = new HashSet<>();
        for(int right = 9;right<s.length();right++){
            String window = s.substring(right-9,right+1);
            if(set.contains(window)){
                result.add(window);
            }
            else{
                set.add(window);
            }
        }
        return new ArrayList<>(result);
    }
}