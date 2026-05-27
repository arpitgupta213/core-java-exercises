package com.exercises.producercomsumer;

import static java.lang.Thread.sleep;

import java.util.concurrent.BlockingQueue;

public class Producer {
    private String itemName;
    private BlockingQueue<String> inventory;

    public Producer(BlockingQueue<String> inventory, String itemName) {
        this.inventory = inventory;
        this.itemName = itemName;
    }

    public void produceItem() {
        for(int i=0; i<20; i++) {
            try {
                inventory.put(itemName + i);
                System.out.println("Producing item: " + itemName + i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
