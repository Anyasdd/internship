class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> index = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int number = nums[i];
            int number2 = target - number;

            if (index.containsKey(number2)) {
                return new int[]{index.get(number2), i};
            }
            index.put(number, i);
        }
        return new int[0];
    }
}
