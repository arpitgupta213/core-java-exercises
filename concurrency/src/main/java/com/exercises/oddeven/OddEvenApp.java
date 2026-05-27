package com.exercises.oddeven;

public class OddEvenApp {
    private static int counter = 0;
    private Object lock = new Object();

    public void printEven() {
        synchronized (lock) {
            while (counter <= 20) {
                if (counter % 2 == 0) {
                    System.out.println(Thread.currentThread().getId() + " is printing even: " + counter);
                    counter++;
                    lock.notify();
                } else {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    public void printOdd() {
        synchronized (lock) {
            while (counter <= 20) {
                if (counter % 2 != 0) {
                    System.out.println(Thread.currentThread().getId() + " is printing odd: " + counter);
                    counter++;
                    lock.notify();
                } else {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        OddEvenApp oddEvenApp = new OddEvenApp();
        Thread t1 = new Thread(oddEvenApp::printEven);
        Thread t2 = new Thread(oddEvenApp::printOdd);
        t1.start();
        t2.start();
    }
}
