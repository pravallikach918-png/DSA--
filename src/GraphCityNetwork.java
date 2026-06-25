package civiceye;
import java.util.*;

public class GraphCityNetwork {

    private int vertices;
    private LinkedList<Integer>[] adj;

    GraphCityNetwork(int v) {

        vertices = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++)
            adj[i] = new LinkedList<>();
    }

    void addRoad(int v, int w) {

        adj[v].add(w);
        adj[w].add(v);
    }

    void BFS(int start) {

        boolean[] visited =
                new boolean[vertices];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {

            int node = queue.poll();

            System.out.print(node + " ");

            for (int n : adj[node]) {

                if (!visited[n]) {

                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
    }
}