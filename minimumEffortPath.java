class Pair{
    int row,col,effort;
    Pair(int row, int col, int effort){
        this.row = row;
        this.col = col;
        this.effort = effort;
    }
}

class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        int[][] dist = new int[m][n];
        // Arrays.fill(dist, Integer.MAX_VALUE); doesnt work on 2d arrays
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[0][0] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)-> Integer.compare(a.effort , b.effort));
        pq.offer(new Pair(0,0,0));

        int[] dx = {0,0,1,-1};
        int[] dy = {1,-1,0,0};

        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int r = curr.row;
            int c = curr.col;
            int e = curr.effort;

            if(e > dist[r][c]) continue; //the effort we just got right now is not less than the one wwe already have in the dist array
            if(r == m-1 && c== n-1) return e;

            for(int i=0; i<4; i++){
                int nr = r + dx[i];
                int nc = c + dy[i];

                if(nr<0 || nr>=m || nc<0 || nc>=n) continue;

                int step = Math.abs(heights[r][c] - heights[nr][nc]);
                int ne = Math.max(step , e);

                if(ne < dist[nr][nc]){
                    dist[nr][nc] = ne;
                    pq.add(new Pair(nr, nc, ne));
                }
            }
        }
        return 0; // for 1x1 grid; otherwise destination will be returned earlier
    }
}
