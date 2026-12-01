class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        if(purchaseAmount % 10 == 0)
        return 100 - purchaseAmount;

        return 100 - roundOff(purchaseAmount);
    }
    public int roundOff(int x){
        int lower = (x / 10)  * 10;
        int upper = ((x / 10) + 1) * 10;

        if( x % 10 == 5)
        return upper;

        return x - lower < upper - x ? lower : upper;
    }
}