class Solution {
    public int minimumTimeToInitialState(String word, int k) {

        StringBuilder sb = new StringBuilder(word);
        int n = word.length();
        int c = 0;

        while (sb.length() > 0) {

            if (sb.length() >= k) {
                sb.delete(0, k);
            } else {
                sb.delete(0, sb.length());
            }

            c++;

            if (sb.length() == 0) {
                return c;
            }

            if (word.startsWith(sb.toString())) {
                return c;
            }
        }

        return c;
    }
}