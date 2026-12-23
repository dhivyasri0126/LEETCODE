
class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];

        Arrays.fill(last, -1);

        long current = 0;
        long total = 0;

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            int index = ch - 'a';

            current += i - last[index];

            last[index] = i;

            total += current;
        }

        return total;
    }
}
