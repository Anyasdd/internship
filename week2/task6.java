class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencies = new HashMap<>();

        for (int number : nums) {
            int count = frequencies.getOrDefault(number, 0);
            frequencies.put(number, count + 1);
        }

        List<List<Integer>> numbersByFrequency = new ArrayList<>();

        for (int frequency = 0; frequency <= nums.length; frequency++) {
            numbersByFrequency.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            int number = entry.getKey();
            int frequency = entry.getValue();
            numbersByFrequency.get(frequency).add(number);
        }

        int[] result = new int[k];
        int resultIndex = 0;

        for (int frequency = nums.length; frequency >= 1; frequency--) {
            for (int number : numbersByFrequency.get(frequency)) {
                result[resultIndex] = number;
                resultIndex++;

                if (resultIndex == k) {
                    return result;
                }
            }
        }

        return result;
