class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set <Integer> list1 = new HashSet<>();
        Set <Integer> list2 = new HashSet<>();
        for (int number : nums1) {
            list1.add(number);
        }
        for (int number : nums2) {
            list2.add(number);
        }

        List <Integer> finalList1 = new ArrayList<>();
        List <Integer> finalList2 = new ArrayList<>();

        for (int number : list1) {
            if (!list2.contains(number)) {
                finalList1.add(number);
            }
        }

        for (int number : list2) {
            if (!list1.contains(number)) {
                finalList2.add(number);
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        result.add(finalList1);
        result.add(finalList2);
        return result;
    }
}
