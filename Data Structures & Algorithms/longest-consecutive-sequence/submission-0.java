class Solution {
    public int longestConsecutive(int[] nums) {
        int result = 0;
        Set<Integer> set = new HashSet<>();
        for (int num: nums) {
            set.add(num);
        }
        for(int num: nums) {
            if(!set.contains(num-1)) {
                int length = 1;
                while(set.contains(num+length)) {
                    length++;
                }
                result = Math.max(length, result);
            }
        }
        return result;
    }
}
