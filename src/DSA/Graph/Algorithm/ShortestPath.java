package DSA.Graph.Algorithm;

import java.util.*;

public class ShortestPath {
    public static void bfs(List<List<Integer>> adj, int S, List<Integer> par, List<Integer> dist){
        Queue<Integer> que = new LinkedList<>();
        boolean[] visited = new boolean[adj.size()];

        que.add(S);
        dist.set(S,0);

        while(!que.isEmpty()){
            int curr = que.poll();

            for(int i : adj.get(curr)){
                if(dist.get(i) == -1){
                    que.add(i);
                    par.set(i,curr);
                    dist.set(i,dist.get(curr)+1);
                }
            }
        }

    }

    public static void shortestPath(List<List<Integer> > graph, int S, int D, int V){

        List<Integer> par = new ArrayList<>(Collections.nCopies(V,-1));
        List<Integer> dist = new ArrayList<>(Collections.nCopies(V,-1));

        bfs(graph,S,par,dist);

        if(dist.get(D) == -1){
            System.out.println("Source and destination are not connected");
            return;
        }

        int curr = D;
        System.out.print(curr+" ");
        while(par.get(curr)!=-1){
            curr=par.get(curr);
            System.out.print(curr+" ");
        }
        System.out.println();

        System.out.println("Distance from source to destination is: "+dist.get(D));
    }

    public static void main(String[] args)
    {
        int V = 8;
        int S = 2, D = 6;
        List<List<Integer> > edges = Arrays.asList(
                Arrays.asList(0, 1), Arrays.asList(1, 2),
                Arrays.asList(0, 3), Arrays.asList(3, 4),
                Arrays.asList(4, 7), Arrays.asList(3, 7),
                Arrays.asList(6, 7), Arrays.asList(4, 5),
                Arrays.asList(4, 6), Arrays.asList(5, 6));

        // List to store the graph as an adjacency list
        List<List<Integer> > graph = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> edge : edges) {
            graph.get(edge.get(0)).add(edge.get(1));
            graph.get(edge.get(1)).add(edge.get(0));
        }

        shortestPath(graph, S, D, V);
    }
}
