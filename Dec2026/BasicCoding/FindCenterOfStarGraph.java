package Dec2026.BasicCoding;

public class FindCenterOfStarGraph {
    public int findCenter(int[][] edges){

        int a = edges[0][0];
        int b = edges[0][1];

        if(a == edges[1][0] || a == edges[1][1]){
            return a;
        }
        return b;

    }

    public static void main(String[] args) {
        int[][] edges = new int[][]{{1, 2}, {5, 1}, {1, 3}, {1, 4}};


        FindCenterOfStarGraph obj = new FindCenterOfStarGraph();
        int result = obj.findCenter(edges);
        System.out.print("Center : "+ result);

    }
}
