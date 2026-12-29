class Solution {
    public int minPairSum(int[] nums) {
        
        int [] arr= new int[nums.length/2];

        Arrays.sort(nums);

        for(int i=0; i<nums.length/2; i++){
            arr[i]=nums[i]+nums[nums.length-i-1];
        }

        int max=0;

        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
}
