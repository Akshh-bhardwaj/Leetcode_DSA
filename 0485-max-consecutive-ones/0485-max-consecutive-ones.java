class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
     int currCount = 0;

    for (int i = 0; i < nums.length; i++) {
        if (nums[i] == 1) {
            currCount++;
          
        } 
        else {
            currCount = 0;
        }
        maxCount=Math.max(maxCount,currCount);
    }

    return maxCount;
}
}
 
    
