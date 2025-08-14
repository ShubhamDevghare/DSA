/*
42. Trapping Rain Water

Que :
Given n non-negative integers representing an elevation map where the width of each bar is 1,
compute how much water it can trap after raining.

Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
Output: 6
Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1].
In this case, 6 units of rain water (blue section) are being trapped.

*/

/*
Problem Understanding:
----------------------
- Each element height[i] is the height of a bar at position i.
- Water can be trapped only if there are taller bars on both sides to hold it.
*/

/*
Approach (Prefix  and Suffix)
Time complexity : O(n)
Space complexity : O(n)
 */


public class PS_TrappingRainWater_1 {
        public int trap(int[] height) {
            int n = height.length;
            if (n == 0) return 0;

            int[] prefixMax = new int[n];
            int[] suffixMax = new int[n];

            prefixMax[0] = height[0];
            for (int i = 1; i < n; i++) {
                prefixMax[i] = Math.max(prefixMax[i - 1], height[i]);
            }

            suffixMax[n - 1] = height[n - 1];
            for (int i = n - 2; i >= 0; i--) {
                suffixMax[i] = Math.max(suffixMax[i + 1], height[i]);
            }

            int trapped = 0;
            for (int i = 0; i < n; i++) {
                trapped += Math.min(prefixMax[i], suffixMax[i]) - height[i];
            }

            return trapped;
        }
    }
/*
Let’s break it down:
You have four main loops:

Building prefixMax array → runs n - 1 times → O(n)
Building suffixMax array → runs n - 1 times → O(n)

Final trapped water calculation → runs n times → O(n)
The first if (n == 0) check is O(1) (constant time).

Total:
O(n) + O(n) + O(n) = O(3n)

In Big-O notation, constants are ignored:
O(3n) → O(n)

Why O(n)?
Because every loop touches each element only once, no nested loops.

Space complexity
You use two extra arrays prefixMax and suffixMax, each of size n → O(n) extra space.





 */