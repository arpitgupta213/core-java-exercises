package com.exercises.threadcommunication;

import static java.lang.Thread.sleep;

import java.util.List;

public class Producer implements Runnable {
    private final Inventory inventory;
    private final String itemName;

    public Producer(Inventory inventory, String itemName) {
        this.inventory = inventory;
        this.itemName = itemName;
    }

    @Override
    public void run() {
        int counter = 0;
        try {
            while(counter <= 5) {
                synchronized (inventory) {
                    if(inventory.getInventory().size() == inventory.getCapacity()) {
                        System.out.println("Inventory full. Waiting...");
                        inventory.wait();
                    }
                    inventory.getInventory().add(itemName + counter);
                    System.out.println("Produced item: " + itemName + counter);
                    counter++;
                    inventory.notifyAll();
                }
                sleep(100);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
