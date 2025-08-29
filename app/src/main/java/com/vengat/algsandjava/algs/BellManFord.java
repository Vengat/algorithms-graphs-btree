package com.vengat.algsandjava.algs;

import java.util.ArrayList;

public class BellManFord {

    static class Graph {
        int V, E;
        ArrayList<ArrayList<Integer>> edges;

        Graph(int V, int E) {
            this.V = V;
            this.E = E;
            edges = new ArrayList<>(E);
            for (int i = 0; i < E; i++) {
                edges.add(new ArrayList<>());
            }
        }

        public void addEdge(int u, int v, int w) {
            edges.get(u).add(v);
            edges.get(u).add(w);
        }

        public void addEdge(ArrayList<ArrayList<Integer>> edges, int u, int v, int w) {
            edges.get(u).add(v);
            edges.get(u).add(w);
        }

        public void addEdge(ArrayList<ArrayList<Integer>> edges, int u, int v) {
            edges.get(u).add(v);
        }
    }
    // bellman ford algorithm for shortest path

    public static void bellmanford_latest(Graph g, ArrayList<ArrayList<Integer>> edges, int src) {
        int V = g.V;
        int E = g.E;
        int[] dist = new int[V];
        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
        }
        dist[src] = 0;
        // for (int i = 0; i < V - 1; i++) {
        // for (int j = 0; j < E; j++) {
        // if (dist[edges.get(j).get(0)] != Integer.MAX_VALUE
        // && dist[edges.get(j).get(0)] + edges.get(j).get(2) <
        // dist[edges.get(j).get(1)]) {
        // dist[edges.get(j).get(1)] = dist[edges.get(j).get(0)] + edges.get(j).get(2);
        // }
        // }
        // }

        for (int i = 0; i < V - 1; i++) {
            for (int j = 0; j < E; j++) {
                int source = edges.get(j).get(0);
                int dest = edges.get(j).get(1);
                int weight = edges.get(j).get(2);
                if (dist[source] != Integer.MAX_VALUE && dist[source] + weight < dist[dest]) {
                    // System.out.println("Graph contains negative weight cycle");
                    dist[dest] = dist[source] + weight;
                }
            }
        }
        for (int i = 0; i < E; i++) {
            int x = edges.get(i).get(0);
            int y = edges.get(i).get(1);
            int weight = edges.get(i).get(2);
            if (dist[x] != Integer.MAX_VALUE && dist[x] + weight < dist[y]) {
                System.out.println("Graph contains negative weight cycle");
            }
        }
        System.out.println("Vertex Distance from Source");
        for (int i = 0; i < V; i++) {
            System.out.println(i + "\t\t" + dist[i]);
        }
    }

    // describe int[][] graph the first dimension is the edge, the second dimension
    // is the edge's source, destination, and weight
    // describe int V as the number of vertices
    public static void bellmanFord(int[][] graph, int V, int E, int src) {
        int[] dist = new int[V];
        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
        }
        dist[src] = 0;
        for (int i = 0; i < V - 1; i++) {
            for (int j = 0; j < E; j++) {
                if (dist[graph[j][0]] != Integer.MAX_VALUE && dist[graph[j][0]] + graph[j][2] < dist[graph[j][1]]) {
                    dist[graph[j][1]] = dist[graph[j][0]] + graph[j][2];
                }
            }
        }
        for (int i = 0; i < E; i++) {
            int x = graph[i][0];
            int y = graph[i][1];
            int weight = graph[i][2];
            if (dist[x] != Integer.MAX_VALUE && dist[x] + weight < dist[y]) {
                System.out.println("Graph contains negative weight cycle");
            }
        }
        System.out.println("Vertex Distance from Source");
        for (int i = 0; i < V; i++) {
            System.out.println(i + "\t\t" + dist[i]);
        }
    }

    public static void main(String[] args) {
        int V = 5;
        int E = 8;
        int[][] graph = {
                // describe the graph as an adjacency list
                { 0, 1, -1 },
                { 0, 2, 4 },
                { 1, 2, 3 },
                { 1, 3, 2 },
                { 1, 4, 2 },
                { 3, 2, 5 },
                { 3, 1, 1 },
                { 4, 3, -3 }
        };

        bellmanFord(graph, V, E, 0);

        Graph g = new Graph(5, 8);
        ArrayList<ArrayList<Integer>> edges = new ArrayList<>();
        for (int i = 0; i < E; i++) {
            edges.add(new ArrayList<>());
        }
        g.addEdge(edges, 0, 1, -1);
        g.addEdge(edges, 0, 2, 4);
        g.addEdge(edges, 1, 2, 3);
        g.addEdge(edges, 1, 3, 2);
        g.addEdge(edges, 1, 4, 2);
        g.addEdge(edges, 3, 2, 5);
        g.addEdge(edges, 3, 1, 1);
        g.addEdge(edges, 4, 3, -3);

        bellmanford_latest(g, edges, 0);
    }
}
