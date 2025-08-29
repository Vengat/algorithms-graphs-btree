package com.vengat.algsandjava.algs;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Prims {

    public static int prims(int[][] graph) {
        // Write your code here.
        int n = graph.length;
        int[] parent = new int[n];
        int[] key = new int[n];
        boolean[] mstSet = new boolean[n];
        for (int i = 0; i < n; i++) {
            key[i] = Integer.MAX_VALUE;
            mstSet[i] = false;
        }
        key[0] = 0;
        parent[0] = -1;
        for (int i = 0; i < n - 1; i++) {
            int u = minKey(key, mstSet);
            mstSet[u] = true;
            for (int v = 0; v < n; v++) {
                if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }
        int sum = 0;
        for (int i = 1; i < n; i++) {
            sum += graph[i][parent[i]];
        }
        return sum;
    }

    private static int minKey(int[] key, boolean[] mstSet) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;
        for (int i = 0; i < key.length; i++) {
            if (!mstSet[i] && key[i] < min) {
                min = key[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

    static class Vertex implements Comparable<Vertex> {
        int id;
        int weight;

        public Vertex(int id, int weight) {
            this.id = id;
            this.weight = weight;
        }

        @Override
        public int compareTo(Vertex other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    public static int[] primsAlgorithm(int[][] graph) {
        int n = graph.length;
        int[] dist = new int[n]; // Cost to connect to MST
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0; // Start from vertex 0

        boolean[] visited = new boolean[n]; // Refactored from inMST to visited

        PriorityQueue<Vertex> pq = new PriorityQueue<>();
        pq.add(new Vertex(0, 0));

        int[] parent = new int[n]; // To store the MST structure
        Arrays.fill(parent, -1);

        while (!pq.isEmpty()) {
            Vertex current = pq.poll();
            int u = current.id;

            if (visited[u])
                continue;
            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (graph[u][v] != 0 && !visited[v] && graph[u][v] < dist[v]) {
                    parent[v] = u;
                    dist[v] = graph[u][v];
                    pq.add(new Vertex(v, dist[v]));
                }
            }
        }

        return dist; // Returns the cost to reach each vertex in the MST
    }

public static void main(String[] args) {
    int[][] graph = new int[][] {
        {0, 2, 0, 6, 0},
        {2, 0, 3, 8, 5},
        {0, 3, 0, 0, 7},
        {6, 8, 0, 0, 9},
        {0, 5, 7, 9, 0}
    };
    System.out.println(prims(graph));
    System.out.println(Arrays.toString(primsAlgorithm(graph)));
}
