class Solution {
    public int minDeletion(String s, int k) {
        char [] ch = s.toCharArray();
        int[] hash = new int[26];

        for(int i = 0; i < s.length(); i++){
            int cur = ch[i] - 'a';

            hash[cur]++;
        }
        Arrays.sort(hash);

        int taken = 0;
        int j = 25;

        while(k-- > 0){
            taken += hash[j--];
        }
        return ch.length - taken;
    }
}