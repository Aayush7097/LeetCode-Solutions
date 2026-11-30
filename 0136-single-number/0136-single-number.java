
class Solution {
    public int singleNumber(int[] nums) {

        // Initially result is 0
        int result = 0;

        // Visit every element
        for (int num : nums) {

            // XOR current element with result
            result = result ^ num;
        }

        // Return the single number
        return result;
    }
}
