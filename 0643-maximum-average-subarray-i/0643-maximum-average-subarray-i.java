class Solution {
    public double maxAvg(int[] nums,int k){
        if(k<0) return 0.0;

        double sum= 0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        double Maxsum=sum;

        for(int l=k;l<nums.length;l++){
            sum+=nums[l]-nums[l-k];
            Maxsum=Math.max(Maxsum,sum);
        }
        return Maxsum/k;
    }
    public double findMaxAverage(int[] nums, int k) {
        return maxAvg(nums,k);
    }
}