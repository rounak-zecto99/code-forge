class Solution {
    public String getHint(String secret, String guess) {
        int[] secretHash = new int[10];
        int[] guessHash = new int[10];

        int bull = 0;

        for(int i = 0; i < secret.length(); i++){
            int s = secret.charAt(i) - '0';
            int g = guess.charAt(i) - '0';

            if(s == g){
                bull++;
            }
            else{
                secretHash[s]++;
                guessHash[g]++;
            }
        }
        int cows = 0;

        for(int i = 0; i < 10; i++){
            cows += Math.min(secretHash[i] , guessHash[i]);
        }

        return new StringBuilder()
        .append(bull)
        .append("A")
        .append(cows)
        .append("B")
        .toString();
    }
}