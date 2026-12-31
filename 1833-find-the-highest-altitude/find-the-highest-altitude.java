class Solution {
    public int largestAltitude(int[] gain) {
        int start = 0;
        int value = 0;
        for(int i = 0 ; i<gain.length ;i++){
            start = gain[i]+ start;
            gain[i] = start;
            if(gain[i]>value) value = gain[i]; 
        }
        
        

        return value;
        
    }
}