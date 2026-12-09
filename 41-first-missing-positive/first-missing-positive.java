class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> set=new HashSet();
        int max=0;
        PriorityQueue<Integer> heap=new PriorityQueue<>();
        for(int i:nums){
            if(i>0){
                if(!set.contains(i)){
                    heap.offer(i);
                }
                set.add(i);
                max=Math.max(max,i);
            }
        }
        for(int i=1; i<max; i++){
            if(set.contains(i)){
                heap.poll();
                if(heap.peek()==i+1){
                    continue;
                }
                else{
                    return i+1;
                }
            }
            else{
                return i;
            }
        }
        return max+1;
    
    
    }
}