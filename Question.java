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


// 2.Ways to reach nth stair
// There are n stairs, a person standing at the bottom wants to reach the top. The person can climb either 1 stair or 2 stairs at a time. Your task is to count the number of ways, the person can reach the top (order does matter).

// Examples:Input: n = 4
// Output: 5
// Explanation: There are five ways to reach 4th stair: {1, 1, 1, 1}, {1, 1, 2}, {2, 1, 1}, {1, 2, 1} and {2, 2}.

// used factorial approch

class Solution {
    int countWays(int n) {
        // your code here
       if(n==0 || n==1) return 1;
       int first=1;
       int second=1;
       int curr=0;
       
       
       for(int i=2;i<=n;i++){
           curr=first+second;
           second=first;
           first=curr;
       }
       return curr;
    }
}



// 3.Subarray with 0 sum
// Given an array of integers, arr[]. Find if there is a subarray (of size at least one) with 0 sum. Return true/false depending upon whether there is a subarray present with 0-sum or not. 

// Examples:

// Input: arr[] = [4, 2, -3, 1, 6]
// Output: true
// Explanation: 2, -3, 1 is the subarray with a sum of 0.

class Solution {
    // Function to check whether there is a subarray present with 0-sum or not.
    static boolean findsum(int arr[]) {
        // Your code here
        HashSet<Integer>set=new HashSet<>();
        int sum=0;
        
        for(int num:arr){
           sum+=num;
           
           if(set.contains(sum) || sum==0){
               return true;
           }
           set.add(sum);
        }
        return false;
    }
}


// 4. merge without extra space
// Given two sorted arrays a[] and b[] of size n and m respectively, the task is to merge them in sorted order without using any extra space. Modify a[] so that it contains the first n elements and modify b[] so that it contains the last m elements.

// Examples:

// Input: a[] = [2, 4, 7, 10], b[] = [2, 3]
// Output: a[] = [2, 2, 3, 4], b[] = [7, 10]
// Explanation: After merging the two non-decreasing arrays, we get, [2, 2, 3, 4, 7, 10]


class Solution {
     public void mergeArrays(int a[], int b[]) {
        int n=a.length;
        int m=b.length;
        int i=n-1;
        int j=0;
        
        while(i>=0 && j<m){
            if(a[i]>b[j]){
                int temp=a[i];
                a[i]=b[j];
                b[j]=temp;
            }
            i--;
            j++;
        }
        Arrays.sort(a);
        Arrays.sort(b);
    
    }
}


// 5.Array leaders
// You are given an array arr of positive integers. Your task is to find all the leaders in the array. An element is considered a leader if it is greater than or equal to all elements to its right. The rightmost element is always a leader.

// Examples:

// Input: arr = [16, 17, 4, 3, 5, 2]
// Output: [17, 5, 2]
// Explanation: Note that there is nothing greater on the right side of 17, 5 and, 2.

class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        ArrayList<Integer>list=new ArrayList<>();
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--){
            if(arr[i]>=max){
                max=arr[i];
                list.add(arr[i]);
            }
        }
        Collections.reverse(list);
        return list;
    }
}


// 6. Given an array arr[] containing only 0s, 1s, and 2s. Sort the array in ascending order.
// Note: You need to solve this problem without utilizing the built-in sort function.

// Examples:

// Input: arr[] = [0, 1, 2, 0, 1, 2]
// Output: [0, 0, 1, 1, 2, 2]
// Explanation: 0s, 1s and 2s are segregated into ascending order.

class Solution {
    // Function to sort an array of 0s, 1s, and 2s
    public void sort012(int[] arr) {
        // code here
        int n=arr.length;
        int c1=0,c2=0,c3=0;
        for(int num:arr){
            if(num==0){
                c1++;
            }else if(num==1){
                c2++;
            }else{
                c3++;
            }
        }
        
        int idx=0;
        while(c1>0){
            arr[idx++]=0;
            c1--;
        }
        while(c2>0){
            arr[idx++]=1;
            c2--;
        }
        while(c3>0){
            arr[idx++]=2;
            c3--;
        }
        
    }
}


// 7.Kth smallest
// Given an integer array arr[] and an integer k, your task is to find and return the kth smallest element in the given array.

// Note: The kth smallest element is determined based on the sorted order of the array.

// Examples :

// Input: arr[] = [10, 5, 4, 3, 48, 6, 2, 33, 53, 10], k = 4
// Output: 5
// Explanation: 4th smallest element in the given array is 5.



class Solution {
    public static int kthSmallest(int[] arr, int k) {
        // Your code here
        PriorityQueue<Integer> minHeap=new PriorityQueue<>();
        
        for(int num:arr){
            minHeap.add(num);
            
        }
        int ans=-1;
        for(int i=0;i<k;i++){
            ans=minHeap.poll();
        }
        return ans;
    }
}

// or

class Solution {
    public int kthSmallest(int[] arr, int k) {
    Arrays.sort(arr);
    int p = arr[k-1];
    return p;
    }
}


// 8. Peak element
// You are given an array arr[] where no two adjacent elements are same, find the index of a peak element. An element is considered to be a peak if it is greater than its adjacent elements (if they exist).

// If there are multiple peak elements, Return index of any one of them. The output will be "true" if the index returned by your function is correct; otherwise, it will be "false".

// Note: Consider the element before the first element and the element after the last element to be negative infinity.

// Examples :

// Input: arr = [1, 2, 4, 5, 7, 8, 3]
// Output: true
// Explanation: arr[5] = 8 is a peak element because arr[4] < arr[5] > arr[6].



class Solution {

    public int peakElement(int[] arr) {
        // code here
        int n=arr.length;
        if(n==1|| arr[0]>arr[1]){
            return 0;
        }
        if(arr[n-1]>arr[n-2]){
            return n-1;
        }
        
        for(int i=1;i<n-1;i++){
            if(arr[i]>arr[i-1] && arr[i]>arr[i+1]){
                return i;
            }
            
        }
        return -1;
    }
}


// 9.Minimum platforms
// Given arrival arr[] and departure dep[] times of trains on the same day, find the minimum number of platforms needed so that no train waits. A platform cannot serve two trains at the same time; if a tr
// Examples:

// Input: arr[] = [900, 940, 950, 1100, 1500, 1800], dep[] = [910, 1200, 1120, 1130, 1900, 2000]
// Output: 3
// Explanation: There are three trains during the time 9:40 to 12:00. So we need a minimum of 3 platforms.

class Solution {
    public int minPlatform(int arr[], int dep[]) {
        //  code here
        Arrays.sort(arr);
        Arrays.sort(dep);
        
        int i=0;
        int j=0;
        int len=0;
        int maxlen=0;
        
        while(i<=arr.length-1){
            if(arr[i]<=dep[j]){
                len++;i++;
            }else{
                len--;
                j++;
            }
            maxlen=Math.max(len,maxlen);
        }
        return maxlen;
        
    }
}


// 10.Detect loop in linked list

    public static boolean detectLoop(Node head) {
        // Add code here
        if(head==null){
            return false;
        }
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }


// 11.   equilibrium point
// Given an array of integers arr[], the task is to find the first equilibrium point in the array.

// The equilibrium point in an array is an index (0-based indexing) such that the sum of all elements before that index is the same as the sum of elements after it. Return -1 if no such point exists. 

// Examples:

// Input: arr[] = [1, 2, 0, 3]
// Output: 2 
// Explanation: The sum of left of index 2 is 1 + 2 = 3 and sum on right of index 2 is 3. 

    public static int equilibriumPoint(int arr[]) {
        // code here
        int n=arr.length;
        int totalsum=0;
        int left=0;
        for(int num:arr){
            totalsum+=num;
        }
        
        for(int i=0;i<n;i++){
           
           totalsum=totalsum-arr[i];
            if(totalsum==left){
                return i+1;
            }
            left+=arr[i];
        }
        
        return -1;
    }



// 12. Remove loop in linked list

/*
class Node
{
    int data;
    Node next;
}
*/

    public static void removeLoop(Node head) {
        // code here
        Node slow=head;
        Node fast=head;
        boolean cycle=false;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(slow==fast){
                cycle=true;
                break;
            }
        }
        
        if(cycle==false){
            return ;
        }
        
        slow=head;
        Node prev=null;
        
        if (slow == fast) {
            while (fast.next != slow) {
                fast = fast.next; // Find the last node in the loop
            }
            fast.next = null; // Break the loop
            return;
        }
        
        while(slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;
        }
        prev.next=null;
        
        
    }


// 13.Next greater element
// You are given an array arr[] of integers, the task is to find the next greater element for each element of the array in order of their appearance in the array. Next greater element of an element in the array is the nearest element on the right which is greater than the current element.
// If there does not exist next greater of current element, then next greater element for current element is -1.

// Examples

// Input: arr[] = [1, 3, 2, 4]
// Output: [3, 4, 4, -1]
// Explanation: The next larger element to 1 is 3, 3 is 4, 2 is 4 and for 4, since it doesn't exist, it is -1.



class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
       int n=arr.length;
       Stack<Integer>st=new Stack<>();
      ArrayList<Integer>ans=new ArrayList<>();
       
       for(int i=n-1;i>=0;i--){
           while(!st.isEmpty() && st.peek()<=arr[i]){
               st.pop();
               
           }
           ans.add(st.isEmpty()?-1:st.peek());
           st.push(arr[i]);
       }
Collections.reverse(ans);
        return ans;
       
    }
}
=======
>>>>>>> 10cda0e83b1521378c1717f282d3fa34edcf7254
