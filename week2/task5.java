class Solution {
    public int longestConsecutive(int[] nums) {
        Set <Integer> list = new HashSet <> ();
        for (int number : nums) {
            list.add(number);
        }

        int maxLength = 0;

        for (int number : list) {
            if (!list.contains(number - 1)) {
                int current = number;
                int length = 1;

                while (list.contains(current + 1)) {
                current++;
                length++;
                }

            maxLength = Math.max(maxLength, length);
            }
        }

        return maxLength;
    }
}
