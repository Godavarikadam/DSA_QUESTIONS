// 1.Minimize the height
// Given a array arr[] and positive integer k denoting heights of towers, you have to modify the height of each tower either by increasing or decreasing them by k only once.

// Find out what could be the possible minimum difference of the height of shortest and longest towers after you have modified each tower. The modified height of the tower can be negative.

// Note: A slight modification of the problem can be found here. 

// Examples:

// Input: arr[] = [1, 5, 8, 10], k = 2
// Output: 5
// Explanation: The array can be modified as [3, 3, 6, 8]. The difference between the largest and the smallest is 8 - 3 = 5.

class Solution {
    public int getMinDiff(int[] arr, int k) {
        // code here
        int n=arr.length;
        if(n==0 || n==1) return 0;
        
        Arrays.sort(arr);
        int diff=arr[n-1]-arr[0];
        int minnum=arr[0]+k;
        int maxnum=arr[n-1]-k;
        
        for(int i=0;i<n-1;i++){
            int min=Math.min(minnum,arr[i+1]-k);
            int max=Math.max(maxnum,arr[i]+k);
            
           diff=Math.min(diff,max-min);
        }
        return diff;
    }
}

