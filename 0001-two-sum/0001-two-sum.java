import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int n=nums.length;
        int[] arr=new int[2];
       for(int i=0;i<n-1;i++){
        int min=nums[i];
        for(int j=i+1;j<n;j++){
            if(nums[j]+min==target){
            arr[0]=i;
            arr[1]=j;
                break;
            }
        }
       } 
       return arr;
    }
}