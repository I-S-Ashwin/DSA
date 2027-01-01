import java.util.*;

class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[][] indexedTasks = new int[n][3];

        for (int i = 0; i < n; i++) {
            indexedTasks[i][0] = tasks[i][0];
            indexedTasks[i][1] = tasks[i][1];
            indexedTasks[i][2] = i;
        }

        Arrays.sort(indexedTasks,
            (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> {
                if (a[0] == b[0])
                    return Integer.compare(a[1], b[1]);
                return Integer.compare(a[0], b[0]);
            });

        int[] result = new int[n];
        long currentTime = 0;
        int i = 0, k = 0;

        while (i < n || !pq.isEmpty()) {
            if (pq.isEmpty() && i < n) {
                currentTime = Math.max(
                    currentTime, indexedTasks[i][0]);
            }

            while (i < n &&
                   indexedTasks[i][0] <= currentTime) {
                pq.offer(new int[]{
                    indexedTasks[i][1],
                    indexedTasks[i][2]
                });
                i++;
            }

            int[] task = pq.poll();
            result[k++] = task[1];
            currentTime += task[0];
        }

        return result;
    }
}