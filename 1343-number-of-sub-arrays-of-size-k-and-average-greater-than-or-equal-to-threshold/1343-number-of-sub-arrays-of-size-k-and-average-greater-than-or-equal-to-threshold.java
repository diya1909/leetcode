import java.util.*;
class Solution {
    public boolean matchThreshold(int sum,int k,int th){
        return sum >= k * th;
    }
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        
        int maxSum=0;
        int windowSum=0;
        int ans=0;
        for(int i=0;i<k;i++){
            windowSum+=arr[i];
        } 
        if(matchThreshold(windowSum, k, threshold)) {
            ans++;
        }      
        maxSum=windowSum;
        for(int left=k;left<arr.length;left++){
            windowSum= windowSum+arr[left]-arr[left-k];
            if(matchThreshold(windowSum,k,threshold))  ans++;
        }
       return ans;

    }
}