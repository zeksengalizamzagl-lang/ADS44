public class Experiment {

    public void runTraversals(Graph g) {

        System.out.println("BFS Traversal:");
        long startBfs = System.nanoTime();

        g.bfs(0);

        long endBfs = System.nanoTime();

        System.out.println("BFS Time: " + (endBfs - startBfs) + " ns");

        System.out.println();

        System.out.println("DFS Traversal:");
        long startDfs = System.nanoTime();

        g.dfs(0);

        long endDfs = System.nanoTime();

        System.out.println("DFS Time: " + (endDfs - startDfs) + " ns");

        System.out.println();
    }

    public void runMultipleTests() {

        int[] sizes = {10, 30, 100};

        for (int size : sizes) {

            Graph graph = createGraph(size);

            System.out.println("=================================");
            System.out.println("Graph Size: " + size);

            if (size == 10) {
                System.out.println("Graph Structure:");
                graph.printGraph();
                System.out.println();
            }

            runTraversals(graph);
        }
    }

    private Graph createGraph(int size) {

        Graph graph = new Graph();

        for (int i = 0; i < size; i++) {
            graph.addVertex(new Vertex(i));
        }

        for (int i = 0; i < size - 1; i++) {
            graph.addEdge(i, i + 1);
        }

        for (int i = 0; i < size - 2; i++) {
            graph.addEdge(i, i + 2);
        }

        return graph;
    }

    public void printResults() {
        System.out.println("Experiments completed successfully.");
    }
}