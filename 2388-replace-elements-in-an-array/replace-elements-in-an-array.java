class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }
        for(int i=0; i<operations.length; i++){
            int z=operations[i][0];
            if(map.containsKey(z)){
                int y=map.get(z);
                int x=operations[i][1];
                nums[y]=x;
                map.put(x, y);
                map.remove(z);
            }
        }
        return nums;
    }
}