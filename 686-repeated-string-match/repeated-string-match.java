class Solution {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int ctr = 0;
        while(sb.length()<b.length()){
            sb.append(a);
            ctr++;
        }
        if(sb.toString().contains(b)) return ctr;
        if(sb.append(a).toString().contains(b)) return ctr+1;
        return -1;
    }
}