package round2questions;

import java.util.PriorityQueue;

public class KthSmallestElement {

    public static void main(String[] args) {
        int[] arr = {4,2,5,8,7,6,1}; // PQ -> 1 2 4 5 6 7 8
        int k = 3;
        System.out.println(findKthSmallestElement(arr, k));
    }

    private static Integer findKthSmallestElement(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int n : arr) {
            minHeap.offer(n);
        }

        for(int i = 0; i < k - 1; i++){
            minHeap.poll();
        }
        return minHeap.peek();
    }

}
