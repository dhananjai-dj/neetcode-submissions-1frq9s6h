class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            String sortedString = getSortedString(str);
            map.computeIfAbsent(sortedString, k -> new ArrayList()).add(str);
        }
        return new ArrayList<>(map.values());
    }

    private String getSortedString(String str) {
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
