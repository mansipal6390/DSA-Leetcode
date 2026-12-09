class Solution {
    public int maximum69Number (int num) {
        char[] chardigit = String.valueOf(num).toCharArray();
        for(int i = 0 ; i<chardigit.length ; i++){
        if(chardigit[i] =='6'){
            chardigit[i] ='9';
            break;
        }
        }
        return Integer.parseInt(new String(chardigit));
    }
}