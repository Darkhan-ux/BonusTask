import java.util.Arrays;

class Graph {
    private int vertices;
    private int[][] adjMatrix;

    public Graph(int vertices) {
        this.vertices = vertices;
        adjMatrix = new int[vertices][vertices];

        // инициализируем "нет ребра" как 0
        // (если хочешь, можно использовать Integer.MAX_VALUE, но так проще для учебы)
    }

    // добавление ребра с весом
    public void addEdge(int src, int dest, int weight) {
        adjMatrix[src][dest] = weight;
        adjMatrix[dest][src] = weight; // если граф неориентированный
    }

    // алгоритм Дейкстры
    public void dijkstra(int start) {
        int[] dist = new int[vertices];
        boolean[] visited = new boolean[vertices];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[start] = 0;

        for (int i = 0; i < vertices - 1; i++) {

            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < vertices; v++) {
                if (!visited[v] &&
                        adjMatrix[u][v] != 0 &&
                        dist[u] != Integer.MAX_VALUE &&
                        dist[u] + adjMatrix[u][v] < dist[v]) {

                    dist[v] = dist[u] + adjMatrix[u][v];
                }
            }
        }

        printSolution(dist, start);
    }

    // найти вершину с минимальной дистанцией
    private int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < vertices; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    // вывод результата
    private void printSolution(int[] dist, int start) {
        System.out.println("Shortest paths from vertex " + start + ":");

        for (int i = 0; i < vertices; i++) {
            System.out.println(start + " -> " + i + " = " + dist[i]);
        }
    }
}

// тест
public class Main {
    public static void main(String[] args) {
        Graph g = new Graph(5);

        g.addEdge(0, 1, 10);
        g.addEdge(0, 2, 3);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 2);
        g.addEdge(2, 3, 8);
        g.addEdge(3, 4, 7);

        g.dijkstra(0);
    }
}