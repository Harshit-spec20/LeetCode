class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int targetLen = s.length();

        for (int i = 0; i < words.length; i++) {
            sb.append(words[i]);

            if (sb.length() == targetLen) {
                return sb.toString().equals(s);
            }
            if (sb.length() > targetLen) {
                return false;
            }
        }

        return false;
    }
}