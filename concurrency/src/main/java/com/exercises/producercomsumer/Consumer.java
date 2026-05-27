package com.exercises.producercomsumer;

import static java.lang.Thread.sleep;

import java.util.concurrent.BlockingQueue;

public class Consumer {
    BlockingQueue<String> inventory;

    public Consumer(BlockingQueue<String> inventory) {
        this.inventory = inventory;
    }

    public void consumeItem() {
        String item = null;
        while(true) {
            try {
                item = inventory.take();
                System.out.println("Consuming item: " + item);
                //Processing time
                sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
