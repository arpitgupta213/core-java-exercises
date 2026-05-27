package com.exercises.producercomsumer;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class InventoryApplication {
    public static void main(String[] args) {
        BlockingQueue<String> inventory = new ArrayBlockingQueue<String>(4);
        Producer producer = new Producer(inventory, "GroceryItem");
        Consumer consumer = new Consumer(inventory);
        Thread producerThread = new Thread(new Runnable() {
            @Override
            public void run() {
                producer.produceItem();
            }
        });
        Thread consumerThread = new Thread(new Runnable() {
            @Override
            public void run() {
                consumer.consumeItem();
            }
        });
        producerThread.start();
        consumerThread.start();
    }
}
