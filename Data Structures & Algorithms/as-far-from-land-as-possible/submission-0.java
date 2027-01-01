class Solution {
    public int maxDistance(int[][] grid) {
        int n= grid.length;
        Queue<int []>q=new LinkedList<>();
        int water=0;
        int[] dx={1,-1,0,0};
        int []dy={0,0,1,-1};
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    q.offer(new int[]{i,j});
                }else{
                    water++;
                }
            }
        }
        //edge case
        if(water==0 || water==n*n){
            return -1;
        }
        int dist=-1;
        while(!q.isEmpty()){
            int size=q.size();
            dist++;

            for(int i=0;i<size;i++){
                int [] curr=q.poll();
                int r=curr[0];
                int c=curr[1];

                for(int d=0;d<4;d++){
                    int nr=r+dx[d];
                    int nc=c+dy[d];
                    if(nr>=0 && nr<n && nc>=0 && nc<n && grid[nr][nc]==0){
                        grid[nr][nc]=1;
                        q.offer(new int []{nr,nc,dist+1});
                    }
                }
            }
        }
        return dist;
        
    }
}