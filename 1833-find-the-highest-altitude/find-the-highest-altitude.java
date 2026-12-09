class Solution {
    public int largestAltitude(int[] gain) {
        int []temp =new int[gain.length+1];
        temp[0]=0;
        int max=temp[0];
        for(int i=1; i<=gain.length; i++){ 
            temp[i]=temp[i-1]+gain[i-1];
            max=Math.max(max,temp[i]);
        }
        return max;
    }
}