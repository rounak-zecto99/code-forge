class Solution {
    int high;
    int min;
    List<Integer> list;

    public List<Integer> sequentialDigits(int low, int high) {

        this.high = high;
        this.min = low;
        this.list = new ArrayList<>();

        int digit = 0;
        int temp = low;

        while(low > 0){
            digit++;
            low /= 10;
        }

        helper(digit);
        return list;
    }

    void helper(int digit){
        if(digit > 9)
        return;
        
        for(int i = 1; i <= 10 - digit; i++){
            int num = digitGen(i,digit);

            if(num < min){
                continue;
            }

            if(num <= high){
                list.add(num);
            }
            else{
                return;
            }
        }
        helper(digit + 1);
    }
    int digitGen(int start , int len){
        int n = start;

        for(int i = 1; i < len; i++){
            n = n*10 + (start + i);
        }
        return n;
    }
}