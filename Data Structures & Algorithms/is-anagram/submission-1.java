class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        int n = s.length();
        Map<Character, Integer> table = new HashMap<>();
        for (int i = 0; i < n; i++) {
            table.merge(s.charAt(i), 1, Integer::sum);
        }
        for (int i = 0; i < n; i++) {
            if (!table.containsKey(t.charAt(i)))
                return false;
            table.compute(t.charAt(i), (key, value) -> --value);
        }
        for (int value : table.values()) {
            if (value != 0)
                return false;
        }
        return true;
    }
}
