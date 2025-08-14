public class SWT_MaximumSumOf_K_ConsecutiveElements {

    public int maxSum(int[] arr, int k) {
        int windowSum = 0;

        // sum of first K elements
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;

        // slide the window and Adjust result
        for (int end = k; end < arr.length; end++) {
            windowSum += arr[end] - arr[end - k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
}
