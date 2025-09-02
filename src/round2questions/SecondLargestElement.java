package round2questions;

/*
      Time Complexity -> O(n)
      Space Complexity -> O(1)
 */

import java.util.PriorityQueue;

public class SecondLargestElement {

    public static void main(String[] args) {
        int[] arr1 = {4,5,3,2,1};
        int[] arr2 = {};
        int[] arr3 = {5,5,4};
        int[] arr4 = {5,5,5};
        int[] arr5 = {-1,0,-4,-5,10,-10};
        int[] arr6 = {-1,-1,-1};
        System.out.println(findSecondLargestElement(arr1));
        System.out.println(findSecondLargestElement(arr2));
        System.out.println(findSecondLargestElement(arr3));
        System.out.println(findSecondLargestElement(arr4));
        System.out.println(findSecondLargestElement(arr5));
        System.out.println(findSecondLargestElement(arr6));

        System.out.println(KthElement(arr1, 0));
    }

    private static int findSecondLargestElement(int[] arr) {
        if(arr.length == 0 || arr.length == 1) return -1;           // If the array has one or zero elements, should return -1.
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for(int num: arr) {
            if(max < num){
                secondMax = max;
                max = num;
            } else if (secondMax < num && max != num) {                  // If the elements in the array have more than one.
                secondMax= num;
            }
        }
        if(secondMax == Integer.MIN_VALUE) return  max;              // If the elements in the array are same
        return secondMax;
    }

    // TC -> O(n log(k))
    // SC -> O(k)
    private static Integer KthElement(int[] arr, int k) {
        if(arr == null || arr.length < k || k <= 0) return -1;

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);
        for (int num: arr){
            if(minHeap.size() < k){
                minHeap.offer(num);
            }
            else if(num > minHeap.peek()){
                minHeap.poll();
                minHeap.offer(num);
            }
        }
        return minHeap.size() == k ? minHeap.peek() : -1;

    }

}
