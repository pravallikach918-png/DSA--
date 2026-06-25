package civiceye;
public class DijkstraRouting {

    static final int V = 6;

    int minDistance(int dist[],
                    boolean sptSet[]) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < V; v++) {

            if (!sptSet[v] &&
                    dist[v] <= min) {

                min = dist[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    void dijkstra(int graph[][], int src) {

        int dist[] = new int[V];

        boolean sptSet[] =
                new boolean[V];

        for (int i = 0; i < V; i++) {

            dist[i] = Integer.MAX_VALUE;
            sptSet[i] = false;
        }

        dist[src] = 0;

        for (int count = 0;
             count < V - 1;
             count++) {

            int u =
                    minDistance(dist, sptSet);

            sptSet[u] = true;

            for (int v = 0; v < V; v++) {

                if (!sptSet[v]
                        && graph[u][v] != 0
                        && dist[u] != Integer.MAX_VALUE
                        && dist[u] + graph[u][v]
                        < dist[v]) {

                    dist[v] =
                            dist[u] +
                                    graph[u][v];
                }
            }
        }

        for (int i = 0; i < V; i++) {

            System.out.println(
                    "Location " + i +
                            " Distance " +
                            dist[i]);
        }
    }
}

