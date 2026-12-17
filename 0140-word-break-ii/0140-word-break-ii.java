class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> wordBreak(String s, List<String> wordDict) {
         helper(s,wordDict,0,"");
         return ans;
    }

    public void helper(String s, List<String> wordDict, int index, String sb){
        if(index == s.length()){
            ans.add(sb.substring(0,sb.length() - 1));
            return;
        }

        for(int i = index; i <= s.length(); i++){
            if(wordDict.contains(s.substring(index,i))){
                helper(s,wordDict , i , sb + s.substring(index,i) + " ");
            }
        }
    }
}