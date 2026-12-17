class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i : nums) {
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue((a,b)->map.get(b)-map.get(a));
        int[] ans = new int[k];
        for(int i : map.keySet()) {
            pq.add(i);
        }
        int j=0;
        while(k != 0) {
            ans[j] = pq.poll();
            j++;
            k--;
        }
        return ans;
    }
}
/*  HashMap<Integer, Integer> map = new HashMap<>();
        for(int i : nums) {
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        ArrayList<Integer> al = new ArrayList<>(map.keySet());
        al.sort((a,b)->map.get(b)-map.get(a));
        int[] ans = new int[k];
        for(int i=0;i<k;i++) {
            ans[i] = al.get(i);
        }
        return ans; */
/* 
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.keySet());

        list.sort((a, b) -> map.get(b) - map.get(a));

        int[] ans = new int[k];

        for(int i = 0; i < k; i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}
 */