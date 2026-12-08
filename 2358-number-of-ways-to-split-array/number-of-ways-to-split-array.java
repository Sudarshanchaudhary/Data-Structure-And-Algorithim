class Solution {
    public int waysToSplitArray(int[] nums) {
        long answer=0;

        for(int i=0;i<nums.length;i++){
            answer+=nums[i];
        }

        long left=0;
        int count=0;
        for(int i=0;i<nums.length-1;i++){
            
            left+= nums[i];

            long right= answer-left;

            if(left>=right){
                count++;
            }
        }
        return count;

    }
}