class Solution {
    public int countOdds(int low, int high) {
        int tot = (high - low)+1;
        if(low%2 != 0 && high%2 !=0 ){

            int count = (tot/2)+1 ;
            return count;
        }
        return tot/2 ;

        
        
    }
}