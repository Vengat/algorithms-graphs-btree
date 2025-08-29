package com.vengat.algsandjava.algs;

import java.util.ArrayList;
import java.util.List;

public class Graph {

    private List<Integer>[] adjacencyList;
    int vertices;

    public Graph(int vertices, List<Integer>[] adjacencyList) {
        this.adjacencyList = adjacencyList;
        this.vertices = vertices;
    }

    public void addEdge(int u, int v) {
        adjacencyList[u].add(v);
        adjacencyList[v].add(u);
    }

    public void removeEdge(int u, int v) {
        adjacencyList[u].remove(v);
        adjacencyList[v].remove(u);
    }

    public List<Integer> getAdjacencyList(int u) {
        return adjacencyList[u];
    }

    public int getVertices() {
        return vertices;
    }

    public void setVertices(int vertices) {
        this.vertices = vertices;
    }

    public List<Integer>[] getAdjacencyList() {
        return adjacencyList;
    }

    public void setAdjacencyList(List<Integer>[] adjacencyList) {
        this.adjacencyList = adjacencyList;
    }

    public void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.println("Adjacency list of vertex " + i);
            System.out.print("head");
            for (Integer pCrawl : adjacencyList[i]) {
                System.out.print(" -> " + pCrawl);
            }
            System.out.println("\n");
        }
    }

    public boolean hasEdge(int u, int v) {
        return adjacencyList[u].contains(v);
    }

    public boolean hasVertex(int u) {
        return u < vertices;
    }

    public boolean isEmpty() {
        return vertices == 0;
    }

    public boolean isAdjacent(int u, int v) {
        return adjacencyList[u].contains(v);
    }

    public boolean isEulerian() {
        for (int i = 0; i < vertices; i++) {
            if (adjacencyList[i].size() % 2 != 0) {
                return false;
            }
        }
        return true;
    }

    public boolean hasEulerianPath() {
        int odd = 0;
        for (int i = 0; i < vertices; i++) {
            if (adjacencyList[i].size() % 2 != 0) {
                odd++;
            }
        }
        return odd == 0 || odd == 2;
    }

    public boolean hasCycle() {
        boolean[] visited = new boolean[vertices];
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (hasCycleUtil(i, visited, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasCycleUtil(int u, boolean[] visited, int parent) {
        visited[u] = true;
        for (Integer v : adjacencyList[u]) {
            if (!visited[v]) {
                if (hasCycleUtil(v, visited, u)) {
                    return true;
                }
            } else if (v != parent) {
                return true;
            }
        }
        return false;
    }

    public void removeCycle() {
        boolean[] visited = new boolean[vertices];
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                removeCycleUtil(i, visited, -1);
            }
        }
    }

    private void removeCycleUtil(int u, boolean[] visited, int parent) {
        visited[u] = true;
        for (Integer v : adjacencyList[u]) {
            if (!visited[v]) {
                removeCycleUtil(v, visited, u);
            } else if (v != parent) {
                removeEdge(u, v);
            }
        }
    }

    public void breadth_first_search(int start) {
        boolean[] visited = new boolean[vertices];
        List<Integer> queue = new ArrayList<>();
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int u = queue.remove(0);
            System.out.print(u + " ");
            for (Integer v : adjacencyList[u]) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }
    }

    public void bfs_directed(int start, boolean directed) {
        boolean[] visited = new boolean[vertices];
        List<Integer> queue = new ArrayList<>();
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int u = queue.remove(0);
            System.out.println(u + " ");
            for (Integer v : adjacencyList[u]) {
                if (!visited[v] && directed) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }
    }

    public void depth_first_search(int start) {
        boolean[] visited = new boolean[vertices];
        depth_first_search_util(start, visited);
    }

    private void depth_first_search_util(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");
        for (Integer v : adjacencyList[u]) {
            if (!visited[v]) {
                depth_first_search_util(v, visited);
            }
        }
    }

    public static void main(String[] args) {
        int vertices = 5;
        List<Integer>[] adjacencyList = new List[vertices];
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new ArrayList<>();
        }
        Graph graph = new Graph(vertices, adjacencyList);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.printGraph();
    }

}
