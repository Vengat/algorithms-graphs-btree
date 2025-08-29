package com.vengat.algsandjava.javaexamples;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class FileMeta {

    class AtFile {
        String name;
        Long size;
        String collection;
    }

    class CollectionNode {
        String name;
        Long size;

        CollectionNode(String name, Long size) {
            this.name = name;
            this.size = size;
        }
    }

    private ArrayList<AtFile> atFile;
    private ArrayList<CollectionNode> nodes;
    // private Long totalSize;
    private HashMap<String, Long> agg = new HashMap<>();

    public FileMeta(ArrayList<AtFile> atFile) {
        this.atFile = atFile;
        this.nodes = new ArrayList<>();
    }

    public Long getTotalFileSize() {
        Long totalSize = 0L;
        if (this.atFile.size() == 0 || this.atFile.isEmpty()) {
            return 0L;
        }
        for (AtFile f : atFile) {
            totalSize += f.size;
        }

        return totalSize;
    }

    private PriorityQueue<CollectionNode> getAggregatedCollections(ArrayList<AtFile> atFile) {
        for (AtFile f : atFile) {
            String ky = f.collection;
            agg.put(ky, agg.get(ky) + f.size);
        }

        PriorityQueue<CollectionNode> colPQ = new PriorityQueue<CollectionNode>(agg.size(),
                new Comparator<CollectionNode>() {

                    public int compare(CollectionNode n1, CollectionNode n2) {
                        return (int) (n2.size - n1.size);
                    }
                });

        for (HashMap.Entry<String, Long> cn : agg.entrySet()) {
            colPQ.add(new CollectionNode(cn.getKey(), cn.getValue()));
        }

        return colPQ;
    }

    public ArrayList<CollectionNode> getNTopCollections(int n) {
        PriorityQueue<CollectionNode> colPQ = getAggregatedCollections(this.atFile);

        for (int i = 0; i < n; i++) {
            nodes.add(colPQ.poll());
        }

        return nodes;
    }

}
