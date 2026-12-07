class Triplat implements Comparable<Triplat>{
    int dist;
    int x;
    int y;
    Triplat(int dist,int x,int y){
        this.dist=dist;
        this.x=x;
        this.y=y;
    }
    public int compareTo(Triplat t){
        return Integer.compare(this.dist,t.dist);
    }


}
class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Triplat> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int[] point : points){
            int x=point[0],y=point[1];
            int dist=x*x+y*y;
            pq.add(new Triplat(dist,x,y));
            if(pq.size()>k){
                pq.poll();
            }
        }
        int[][] arr=new int[k][2];
        int i=0;
        while(!pq.isEmpty()){
            Triplat t=pq.poll();
            arr[i][0]=t.x;
            arr[i][1]=t.y;
            i++;
        }
        return arr;

    }
}