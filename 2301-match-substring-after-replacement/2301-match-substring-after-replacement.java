class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = sub.length();

        if (s.length() < n) {
            return false;
        }

        HashMap<Character, Set<Character>> graph = new HashMap<>();

        for (char[] map : mappings) {
            char old = map[0];
            char newC = map[1];

            graph.computeIfAbsent(old, k -> new HashSet<>()).add(newC);
        }

        char initial = sub.charAt(0);

        for (int start = 0; start <= s.length() - n; start++) {
            char ch = s.charAt(start);

            if (ch == initial || (graph.containsKey(initial) && graph.get(initial).contains(ch))) { //we can start window

                int j = 1;
                int i = start + 1;

                if (j == n) {
                    return true;
                }

                while (i < s.length()) {
                    char parent = s.charAt(i);
                    char descendant = sub.charAt(j);

                    if (parent != descendant
                            && !(graph.containsKey(descendant) && graph.get(descendant).contains(parent))) {
                        break;
                    }

                    i++;
                    j++;

                    if (j == n) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}