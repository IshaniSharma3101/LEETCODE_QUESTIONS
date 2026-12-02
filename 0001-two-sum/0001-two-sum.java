

class Solution {
    public int[] twoSum(int[] nums, int target) {
    //     Arrays.sort(nums);
    //     int lp=0;
    //     int rp=nums.length-1;
        int arr[]= new int[2];

    //     while(lp<rp){
    //         if(nums[lp]+nums[rp]==target) {
    //             arr[0]=lp;
    //             arr[1]=rp;
    //     }
    //     if(nums[lp]+nums[rp]>target) rp--;
    //     if(nums[lp]+nums[rp]<target) lp++;
    // }
    // return arr;

    for(int i=0; i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
            if(nums[i]+nums[j]==target) {
            arr[0]=i;
            arr[1]=j;
            break;
            }
        }


    }
    return arr;
}
}