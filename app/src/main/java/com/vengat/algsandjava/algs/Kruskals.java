package com.vengat.algsandjava.algs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Kruskals {

    public List<Edge> kruskals(int[][] graph) {
        int[] parent = new int[graph.length];
        int[] rank = new int[graph.length];
        List<Edge> result = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();

        for (int i = 0; i < graph.length; i++) {
            parent[i] = i;
            for (int j = 0; j < graph.length; j++) {
                if (graph[i][j] != 0) {
                    edges.add(new Edge(i, j, graph[i][j]));
                }
            }
        }

        edges.sort(Edge::compareTo);

        for (Edge edge : edges) {
            int root1 = find(parent, edge.src);
            int root2 = find(parent, edge.dest);

            if (root1 != root2) {
                result.add(edge);
                union(parent, rank, root1, root2);
            }
        }

        return result;
    }

    private int find(int[] parent, int i) {
        if (parent[i] != i) {
            parent[i] = find(parent, parent[i]);
        }
        return parent[i];
    }

    private void union(int[] parent, int[] rank, int x, int y) {
        int xRoot = find(parent, x);
        int yRoot = find(parent, y);

        if (rank[xRoot] < rank[yRoot]) {
            parent[xRoot] = yRoot;
        } else if (rank[yRoot] < rank[xRoot]) {
            parent[yRoot] = xRoot;
        } else {
            parent[yRoot] = xRoot;
            rank[xRoot] = rank[xRoot] + 1;
        }
    }

    class Edge implements Comparable<Edge> {
        int src, dest, weight;

        public Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge compareEdge) {
            return this.weight - compareEdge.weight;
        }
    }
}
