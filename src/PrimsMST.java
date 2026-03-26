import java.util.*;

public class PrimsMST {
    // PART 1 PRIM'S ALGORITHM

    static int[] parent;
    static int[] key;
    static boolean[] inMST;
    static int V;
// import Java's utility library for the PriorityQueue and ArrayList. Then we declare our 3 main arrays that the whole algorithm depends on, and V to store the number of vertices.
    public static List<int[]> primMST(int[][] graph, int src){
        V = graph.length;
        parent = new int[V];
        key = new int[V];
        inMST = new boolean[V];

        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        key[src] = 0;
// set every vertex's cost to infinity (MAX_VALUE) because we haven't found a way to reach them yet. Parent is -1 meaning no connections yet. The starting vertex gets cost 0 because it's free to start there.

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src});
// create a min-heap that sorts by cost. We add the start vertex with cost 0 to kick things off.

        while (!pq.isEmpty()){
            int u = pq.poll()[1];

            if (inMST[u]) continue;
            inMST[u] = true;
// each iteration we pull the cheapest vertex out of the queue. If we already processed it we skip it. Otherwise we mark it as officially in the MST.

            for (int v = 0; v < V; v++){
                int weight = graph[u][v];

                if (weight != 0 && !inMST[v] && weight < key[v]){
                    key[v] = weight;
                    parent[v] = u;
                    pq.offer(new int[]{key[v], v});
                }
            }
        }
// for every neighbor we check 3 things: is there actually an edge, is it not in the MST yet, and is this edge cheaper than what we already know? If all 3 are true, we update the cost and record who connected us
        List<int[]> mstEdges = new ArrayList<>();
        for (int v = 0; v < V; v++){
            if (parent[v] != -1){
                mstEdges.add(new int[]{parent[v], v, graph[parent[v]][v]});
            }
        }
// after the algorithm finishes, parent[] has everything we need. We just loop through and collect each edge as {from, to, weight}
        return mstEdges;
    }

    // PART 2 Print MST
    public static void printMST(List<int[]>mstEdges, String[] labels){
        int totalWeight = 0;
        System.out.println("MST Edges:");
        System.out.println("----------------------------");

        for (int[] edge : mstEdges){
            String u = labels[edge[0]];
            String v = labels[edge[1]];
            int weight = edge[2];
            System.out.printf(" %s -- %s (weight: %d)%n", u, v, weight);
            totalWeight += weight;
        }
// loop through every edge, print it in a readable format using the vertex labels, and add up the total weight as we go
        System.out.println("----------------------------");
        System.out.println("Total MST weight: " + totalWeight);
    }

    // Main
    public static void main(String[] args) {
        String[] labels = {"a","b","c","d","e","f","g","h","i"};
        int V = 9;

        int[][] graph = new int[V][V];

        int[][] edges = {
            {0,1,4},
            {0,7,8},
            {1,2,8},
            {1,7,11},
            {2,3,7},
            {2,5,4},
            {2,8,2},
            {3,4,9},
            {3,5,14},
            {4,5,10},
            {5,6,2},
            {6,7,1},
            {6,8,6},
            {7,8,7},
        };

        for (int[] e : edges) {
            graph[e[0]][e[1]] = e[2];
            graph[e[1]][e[0]] = e[2];
        }

        List<int[]> mst = primMST(graph, 0);
        printMST(mst, labels);
    }
}
