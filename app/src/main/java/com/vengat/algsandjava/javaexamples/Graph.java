package com.vengat.algsandjava.javaexamples;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Graph {

    class Vertex {
        int value;
        int weight;

        public Vertex(int value, int weight) {
            this.value = value;
            this.weight = weight;
        }
    }

    private Vertex vertex;
    private List<Vertex>[] adjacencyList;
    private int number_of_vertices;

    Graph(Vertex vertex, int n) {
        this.vertex = vertex;
        this.number_of_vertices = n;
        adjacencyList = (List<Vertex>[]) new List[n];
        for (int i = 0; i < adjacencyList.length; i++) {
            adjacencyList[i] = new ArrayList<>();
        }
    }

    public void addEdge(Vertex u, Vertex v) {
        adjacencyList[u.value].add(v);
        adjacencyList[v.value].add(u);
    }

    public void removeEdge(Vertex u, Vertex v) {
        adjacencyList[u.value].remove(v);
        adjacencyList[v.value].remove(u);
    }

    public void depth_first_search(Vertex start) {

        if (start == null)
            return;

        boolean[] visited = new boolean[this.number_of_vertices];
        dfs_util(start, visited);
    }

    public void dfs_util(Vertex u, boolean[] visited) {
        visited[u.value] = true;
        System.out.println(u.value);
        for (Vertex v : adjacencyList[u.value]) {
            if (!visited[v.value]) {
                dfs_util(v, visited);
            }
        }
    }

    public void breadth_first_search(Vertex start) {

        if (start == null)
            return;
        boolean[] visited = new boolean[this.number_of_vertices];
        Queue<Vertex> queue = new LinkedList<>();
        queue.add(start);
        visited[start.value] = true;

        while (!queue.isEmpty()) {
            Vertex u = queue.poll();
            System.out.println(u.value);

            for (Vertex v : adjacencyList[u.value]) {
                if (!visited[v.value]) {
                    visited[v.value] = true;
                    queue.add(v);
                }
            }
        }
    }

    public boolean detect_cycle(Vertex start) {

        if (start == null)
            return false;

        boolean[] visited = new boolean[this.number_of_vertices];
        Queue<Vertex> queue = new LinkedList<>();
        Map<Vertex, Vertex> parent = new HashMap<>();
        queue.add(start);
        parent.put(start, null);

        while (!queue.isEmpty()) {
            Vertex u = queue.poll();
            visited[u.value] = true;

            for (Vertex v : adjacencyList[u.value]) {
                if (!visited[v.value]) {
                    visited[v.value] = true;
                    queue.add(v);
                    parent.put(u, v);
                } else if (parent.get(u) != v) {
                    return true;
                }
            }
        }

        return false;
    }

}
