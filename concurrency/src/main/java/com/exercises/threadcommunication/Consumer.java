package com.exercises.threadcommunication;

import static java.lang.Thread.sleep;

import java.util.List;

public class Consumer implements Runnable {
    private Inventory inventory;

    public Consumer(Inventory inventory) {
        this.inventory = inventory;
    }

    @Override
    public void run() {
        try {
            while(true) {
                synchronized (inventory) {
                    if(inventory.getInventory().size() == 0) {
                        System.out.println("Inventory empty. Waiting...");
                        inventory.wait();
                    }
                    System.out.println("Consuming item: " + inventory.getInventory().remove());
                    inventory.notifyAll();
                }
                sleep(500);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
