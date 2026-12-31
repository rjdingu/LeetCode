class Solution {
    public boolean isPalindrome(int x) {

        
        String word = Integer.toString(x);
        String last = "" ;
        int len = word.length();

        if(x>=0){
            for (int i = len-1 ; i>=0 ; i--){
            char l = word.charAt(i);
            last = last+l ; 
            }
        

        }
        return word.equals(last);

        
    }
}