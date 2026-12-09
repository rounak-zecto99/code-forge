class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        if(n < m){
            return false;
        }

        int words = (m + 63) / 64;

        long[][] base = new long[128][words];
        long[][] mask = new long[128][words];

        for(int j = 0; j < m; j++){
            char old = sub.charAt(j);
            base[old][j >> 6] |= 1L << (j & 63);
        }

        for(int c = 0; c < 128; c++){
            System.arraycopy(base[c], 0, mask[c], 0, words);
        }

        for(char[] map : mappings){
            int old = map[0];
            int newC = map[1];

            for(int w = 0; w < words; w++){
                mask[newC][w] |= base[old][w];
            }
        }

        long[] state = new long[words];

        int lastWord = (m - 1) >> 6;
        long lastBit = 1L << ((m - 1) & 63);

        for(int i = 0; i < n; i++){
            int c = s.charAt(i);
            long carry = 1L;

            for(int w = 0; w < words; w++){
                long prev = state[w];

                long shifted = (prev << 1) | carry;
                carry = prev >>> 63;

                state[w] = shifted & mask[c][w];
            }

            if((state[lastWord] & lastBit) != 0){
                return true;
            }
        }

        return false;
    }
}