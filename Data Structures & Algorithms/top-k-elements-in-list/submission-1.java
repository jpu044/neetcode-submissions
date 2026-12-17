class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num: nums)
            frequencyMap.merge(num, 1, Integer::sum);

        List<Integer>[] buckets = new List[n+1];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (Map.Entry<Integer, Integer> entry: frequencyMap.entrySet()) {
            buckets[entry.getValue()].add(entry.getKey());
        }

        int[] result = new int[k];
        int index = 0;
        for(int i=buckets.length-1;i>0 && index <k; i--) {
            for(int num: buckets[i]) {
                result[index++] = num;
                if(index==k) {
                    return result;
                }
            }
        }
        return result;
    }
}
