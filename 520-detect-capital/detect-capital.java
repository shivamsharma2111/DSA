class Solution {
    public boolean detectCapitalUse(String word) {
        if(word.length()<2){
            return true;
        }
        boolean fla=false;
        if(Character.isUpperCase(word.charAt(1)) && Character.isUpperCase(word.charAt(0)) ){
            fla=true;
        }
        for(int i=1; i<word.length(); i++){
            char ch=word.charAt(i);
            if(fla){
                if(!Character.isUpperCase(ch)){
                    return false;
                }
            }
            else{
                if(!Character.isLowerCase(ch)){
                    return false;
                }
            }
        }
        return true;
    }
}