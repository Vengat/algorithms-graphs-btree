package com.vengat.algsandjava.algs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GraphConnectedComponents {

    static Integer number_of_connected_components(Integer n, ArrayList<ArrayList<Integer>> edges) {
        // Write your code here.
        boolean[] visited = new boolean[n];
        List<Integer>[] adjList = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adjList[i] = new ArrayList<>();
        }

        for (ArrayList<Integer> edge : edges) {
            Integer u = edge.get(0);
            Integer v = edge.get(1);
            adjList[u].add(v);
            adjList[v].add(u);
        }

        Integer connected_components = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                connected_components++;
                bfs(i, adjList, visited, connected_components);
            }
        }

        return connected_components;
    }

    static void bfs(int start, List<Integer>[] adjList, boolean[] visited, Integer connected_components) {

        Queue<Integer> queue = new LinkedList<Integer>();
        queue.add(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();

            for (Integer v : adjList[u]) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }
    }

    static boolean is_graph_tree(Integer n, ArrayList<ArrayList<Integer>> edges) {
        // Write your code here.
        Integer connected_components = number_of_connected_components(n, edges);
        return connected_components == 1;
    }

    static Boolean is_it_a_tree(Integer node_count, ArrayList<Integer> edge_start, ArrayList<Integer> edge_end) {
        // Write your code here.
        int n = node_count;
        boolean[] visited = new boolean[n];
        List<Integer>[] adjList = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adjList[i] = new ArrayList<>();
        }

        for (int i = 0; i < edge_start.size(); i++) {
            Integer u = edge_start.get(i);
            Integer v = edge_end.get(i);
            adjList[u].add(v);
            adjList[v].add(u);
        }

        Integer connected_components = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                connected_components++;
                bfs(i, adjList, visited, connected_components);
            }
        }

        return connected_components == 1;
    }

}
