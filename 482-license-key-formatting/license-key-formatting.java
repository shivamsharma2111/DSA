class Solution {
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder str = new StringBuilder();
        int j = 0;
        for (int i = s.length()-1; i >=0; i--) {
            char ch = s.charAt(i);
            if (ch == '-') {
                continue;
            } else if (j < k) {
                if (Character.isDigit(ch)) {
                    str.append(ch);
                    j++;
                    if (j == k && i!=0) {
                        str.append('-');
                        j = 0;
                    }
                } else if (Character.isLetter(ch)) {
                    str.append(Character.toUpperCase(ch));
                    j++;
                    if (j == k && i!=0) {
                        str.append('-');
                        j = 0;
                    }
                }
            }
        } 
        str.reverse();
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)=='-'){
                str.deleteCharAt(i);
            }
            else{
                break;
            }
        }
        return str.toString();
    }
}