class Pair {
    String s;
    int freq;

    public Pair(String s, int freq) {
        this.s = s;
        this.freq = freq;
    }
}

class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a.freq != b.freq) {
                        return Integer.compare(b.freq, a.freq);
                    }

                    return a.s.compareTo(b.s);
                });

        List<String> ans = new ArrayList<>();

        for (String s : words) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        for (String s : map.keySet()) {
            Pair p = new Pair(s, map.get(s));
            pq.offer(p);
        }

        for (int i = 0; i < k; i++) {
            Pair temp = pq.poll();
            ans.add(temp.s);
        }
        return ans;
    }
}