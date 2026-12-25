class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> R = new HashMap<>();
        HashMap<Character, Integer> M = new HashMap<>();

        for (int i = 0; i < ransomNote.length(); i++) {
            R.put(ransomNote.charAt(i),
                    R.getOrDefault(ransomNote.charAt(i), 0) + 1);
        }

        for (int i = 0; i < magazine.length(); i++) {
            M.put(magazine.charAt(i),
                    M.getOrDefault(magazine.charAt(i), 0) + 1);
        }
        for (Character key : R.keySet()) {
            if (!M.containsKey(key) || M.get(key) < R.get(key)) {

                return false;

            }
        }
        return true;
    }
}
