class Solution {
    public int minTimeToReach(int[][] moveTime) {
        int n = moveTime.length;
        int m = moveTime[0].length;

        long dist[][] = new long[n][m];

        for(int i = 0; i < n; i++)
            Arrays.fill(dist[i], Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));

        pq.add(new long[]{0, 0, 0});
        dist[0][0] = 0;

        int dx[] = {-1, 1, 0, 0};
        int dy[] = {0, 0, -1, 1};

        while(!pq.isEmpty()) {
            long curr[] = pq.poll();

            long time = curr[0];
            int x = (int)curr[1];
            int y = (int)curr[2];

            // if(time > dist[x][y])
            //     continue;

            if(x == n-1 && y == m-1)
                return (int)time;

            for(int k = 0; k < 4; k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];

                if(nx < 0 || ny < 0 || nx >= n || ny >= m)
                    continue;

                long nextTime = Math.max(time, moveTime[nx][ny]) + 1;

                if(nextTime < dist[nx][ny]) {
                    dist[nx][ny] = nextTime;
                    pq.add(new long[]{nextTime, nx, ny});
                }
            }
        }

        return -1;
    }
}