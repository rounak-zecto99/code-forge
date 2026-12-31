class Solution {
    public int findCenter(int[][] edges) {
       int a  = edges[0][0]; 
       int b  = edges[0][1];

       int na = edges[1][0]; 
       int nb = edges[1][1];

       if(a == na || a == nb)
       return a;

       return b; 
    }
}