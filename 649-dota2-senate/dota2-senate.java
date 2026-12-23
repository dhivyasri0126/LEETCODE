
class Solution {
    public String predictPartyVictory(String senate) {

        int n = senate.length();

        Queue<Character> q = new LinkedList<>();

        int r = 0;
        int d = 0;

        int banR = 0;
        int banD = 0;

        for(int i = 0; i < n; i++) {

            char c = senate.charAt(i);
            q.offer(c);

            if(c == 'R') {
                r++;
            } else {
                d++;
            }
        }
        while(r > 0 && d > 0) {

            char c = q.poll();

            if(c == 'R') {

                if(banR > 0) {
                    banR--;
                    r--;
                } 
                else {
                    banD++;
                    q.offer(c);
                }

            } else {

                if(banD > 0) {
                    banD--;
                    d--;
                } 
                else {
                    banR++;
                    q.offer(c);
                }
            }
        }

        if(r > 0) {
            return "Radiant";
        }

        return "Dire";
    }
}
