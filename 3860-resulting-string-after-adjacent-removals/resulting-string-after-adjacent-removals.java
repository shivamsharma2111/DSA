class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }
            else{
                int x=Math.abs(st.peek()-ch);
                if(x==1 || x==25){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
        }
        StringBuilder str=new StringBuilder();
        for(char i:st){
            str.append(i);
        }
        return str.toString();
    }
}