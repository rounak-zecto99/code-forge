class Solution {
    public int minRange(int a, int b, int c) {

        int largest = Math.max(a,Math.max(b,c));
        int smallest = Math.min(a,Math.min(b,c));

        int mid = a + b + c - largest - smallest;

        if(largest > smallest + mid){
            return mid;     //smallest + mid - smaallest
        }

        return largest - smallest;

    }
}