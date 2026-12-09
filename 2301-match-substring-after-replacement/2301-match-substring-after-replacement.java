class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = sub.length();

        if(s.length() < n){
            return false;
        }

        boolean[][] graph = new boolean[128][128];

        for(char[] map : mappings){
            char old = map[0];
            char newC = map[1];
            graph[old][newC] = true;
        }

        for(int start = 0; start <= s.length() - n; start++){
            int j = 0;

            while(j < n){
                char parent = s.charAt(start + j);
                char descendant = sub.charAt(j);

                if(parent != descendant && !graph[descendant][parent]){
                    break;
                }

                j++;
            }

            if(j == n){
                return true;
            }
        }

        return false;
    }
}