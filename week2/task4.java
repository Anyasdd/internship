class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> groups = new HashMap<>();

        for (String word : strs) {
            Map<Character, Integer> counts = new HashMap<>();

            for (char letter : word.toCharArray()) {
                int count = counts.getOrDefault(letter, 0);
                counts.put(letter, count + 1);
            }

            List<String> group = groups.get(counts);

            if (group == null) {
                group = new ArrayList<>();
                groups.put(counts, group);
            }

            group.add(word);
        }

        return new ArrayList<>(groups.values());
    }
}
