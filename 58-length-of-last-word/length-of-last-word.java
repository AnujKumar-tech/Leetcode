class Solution {
    public int lengthOfLastWord(String s) {
        int ln = 0;
        for(int i=s.length()-1; i>=0; i--){
            char ch = s.charAt(i);
            if(ch != ' '){
                ln++;
            }
            else if(ln > 0){
                break;
            }
        }
        return ln;
    }
}