package com.exercises.threadcommunication;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class InventoryApplication {
    public static void main(String[] args) {
        Inventory inventory = new Inventory(new LinkedList<>(), 5);
        Producer producer = new Producer(inventory, "grocery");
        Consumer consumer = new Consumer(inventory);
        Thread producerThread = new Thread(producer);
        Thread consumerThread = new Thread(consumer);
        producerThread.start();
        consumerThread.start();
    }
}
