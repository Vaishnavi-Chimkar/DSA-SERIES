class Solution {
    public int encrypt(int n){
        int count = 0;
        int max = 0;
        int temp = n;
        while(temp > 0){
            int digit = temp%10;
            max = Math.max(max,digit);
            count++;
            temp/=10;
        }

        int encrypted = 0;
        for(int i = 0 ; i < count ; i++){
            encrypted = encrypted*10 + max;
        }
        return encrypted;
    }
    public int sumOfEncryptedInt(int[] nums) {
        int sum = 0;
        for(int i = 0 ; i < nums.length ; i++){
            sum += encrypt(nums[i]);
        }
        return sum;
    }
}