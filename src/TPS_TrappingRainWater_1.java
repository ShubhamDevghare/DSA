/*
42. Trapping Rain Water

Que : Given n non-negative integers representing an elevation map where the width of each bar is 1,
compute how much water it can trap after raining.

 */

/*
Problem Understanding:
----------------------
- Each element height[i] is the height of a bar at position i.
- Water can be trapped only if there are taller bars on both sides to hold it.
*/

/*
Approach (Two-pointer solution) — O(n) time, O(1) space:
---------------------------------------------------------
- Use two pointers: left at start, right at end.
- Keep track of the maximum height seen so far from left (leftMax) and from right (rightMax).
- Move pointers inward, and at each step calculate trapped water by comparing heights.
 */

/*
Time complexity : O(n)  (Each element is visited at most once by either left or right. )
                        ( No nested loops, so runtime is O(n). )

Space complexity : O(1) (only variables, no extra arrays).
 */

public class TPS_TrappingRainWater_1 {

    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int trapped = 0;

        while (left <= right) {
          
            //Move Left Pointer // Note 1
            if (height[left] <= height[right]) {  
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    trapped += leftMax - height[left];
                }
                left++;

            }
            //Move Left Pointer // Note 1
            else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    trapped += rightMax - height[right];
                }
                right--;
            }
        }
        return trapped;
    }
}

/*

The idea:
Water trapped at any position depends on:
           __________________________________________________________
          |  min(maxHeightOnLeft, maxHeightOnRight) - currentHeight   |
           ----------------------------------------------------------

- If the left bar is shorter than (or equal to) the right bar,
  then the left side’s max height will be the limiting factor for water on that side.
  That means we can safely process the left pointer first, because:

      - No matter what’s on the right, the trapped water on left is determined by leftMax.
      - And leftMax is already known from scanning left to right.

- Conversely, if the right bar is shorter,
- we process the right pointer first for the same reason.

 */