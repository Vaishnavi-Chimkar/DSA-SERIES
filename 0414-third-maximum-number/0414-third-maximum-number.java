class Solution {
    public int thirdMax(int[] nums) {

        Integer arr[] = new Integer[nums.length];
        for(int i = 0 ;  i < nums.length ; i++){
            arr[i] = nums[i];
        }

        Arrays.sort(arr,Collections.reverseOrder());
        int count = 1;
        for(int i = 1 ; i < arr.length ; i++){
            if(!arr[i].equals(arr[i-1])){
                count++;
            }

            if(count == 3){
                return arr[i];
            }
        }

        return arr[0];
    }
}