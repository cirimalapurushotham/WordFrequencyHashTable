package com.hashmap;

import java.util.LinkedList;

public class LinkedListMap<K, V> {
    private final int size;
    private LinkedList<MyMapNode<K, V>>[] table;

    public LinkedListMap(int size) {
        this.size = size;
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % size;
    }

    public void put(K key, V value) {
        int index = getIndex(key);
        LinkedList<MyMapNode<K, V>> list = table[index];
        for (MyMapNode<K, V> node : list) {
            if (node.getKey().equals(key)) {
                node.setValue(value);
                return;
            }
        }
        list.add(new MyMapNode<>(key, value));
    }

    public V get(K key) {
        int index = getIndex(key);
        LinkedList<MyMapNode<K, V>> list = table[index];
        for (MyMapNode<K, V> node : list) {
            if (node.getKey().equals(key)) {
                return node.getValue();
            }
        }
        return null;
    }

    public void remove(K key) {
        int index = getIndex(key);
        LinkedList<MyMapNode<K, V>> list = table[index];
        list.removeIf(node -> node.getKey().equals(key));
    }

    public void display() {
        for (LinkedList<MyMapNode<K, V>> list : table) {
            for (MyMapNode<K, V> node : list) {
                System.out.println(node.getKey() + " : " + node.getValue());
            }
        }
    }
}
