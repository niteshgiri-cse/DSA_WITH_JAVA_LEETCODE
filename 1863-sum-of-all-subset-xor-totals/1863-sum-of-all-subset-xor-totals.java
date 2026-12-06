class Solution {
    public int solve(int[] nums,int index, int xor){
        if(index==nums.length) return xor;
        int pick=solve(nums,index+1,xor^nums[index]);
        int notPick=solve(nums,index+1,xor);
        return pick+notPick;
    }
    public int subsetXORSum(int[] nums) {
        return solve(nums,0,0);
    }
}