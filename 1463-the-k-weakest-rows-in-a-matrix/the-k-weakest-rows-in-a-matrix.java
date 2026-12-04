class Pair{
    int idx;
    int count;

    public Pair(int idx, int count){
        this.idx = idx;
        this.count = count;
    }
}

class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int[] countMatrix = new int[mat.length];

        // Store the number of soldiers in each row into a 1D matrix.
        int temp = 0;
        for (int[] i : mat) {
            int count = 0;
            for (int j : i) {
                if (j == 1)
                    count++;
            }
            countMatrix[temp++] = count;
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a.count, b.count)
        );

        // compare.
        for (int i = 0; i < countMatrix.length; i++) {
            int count = 0;
            for (int j = 0; j < countMatrix.length; j++) {
                if (i == j)
                    continue;
                if (countMatrix[i] > countMatrix[j])
                    count++;
                if (countMatrix[i] < countMatrix[j])
                    count--;
                if (countMatrix[i] == countMatrix[j] && i < j)
                    count--;
            }
            Pair p = new Pair(i,count);
            pq.offer(p);
        }

        int [] ans = new int[k];

        for(int i = 0; i < k; i++){
            ans[i] = pq.poll().idx;
        }
    return ans;
    }
}