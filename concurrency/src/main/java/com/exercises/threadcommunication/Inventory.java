package com.exercises.threadcommunication;

import java.util.Queue;

public class Inventory {
    private Queue<String> inventoryList;
    private int capacity;

    public Inventory(Queue<String> inventory, int capacity) {
        inventoryList = inventory;
        this.capacity = capacity;
    }
    public Queue<String> getInventory() {
        return inventoryList;
    }

    public int getCapacity() {
        return capacity;
    }
}
