package programs.heaps;

import java.util.PriorityQueue;

/**
 * LeetCode 703: Kth Largest Element in a Stream
 * Design a class to find the kth largest element in a stream.
 * Note that it is the kth largest element in the sorted order, not the kth distinct element.
 */
public class KthLargestStream {
    
    private PriorityQueue<Integer> minHeap;
    private int k;
    
    public KthLargestStream(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>();
        
        for (int num : nums) {
            add(num);
        }
    }
    
    public int add(int val) {
        minHeap.offer(val);
        
        if (minHeap.size() > k) {
            minHeap.poll();
        }
        
        return minHeap.peek();
    }

    public static void main(String[] args) {
        // Test case 1
        KthLargestStream kthLargest = new KthLargestStream(3, new int[]{4, 5, 8, 2});
        System.out.println("Add 3: " + kthLargest.add(3)); // 4
        System.out.println("Add 5: " + kthLargest.add(5)); // 5
        System.out.println("Add 10: " + kthLargest.add(10)); // 5
        System.out.println("Add 9: " + kthLargest.add(9)); // 8
        System.out.println("Add 4: " + kthLargest.add(4)); // 8
    }
}
