class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++) mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        List<Integer> ans=new ArrayList<>();
        for(int key : mp.keySet()){
            if(mp.get(key)>n/3){
                ans.add(key);
            }
        }
        return ans;


    }
}