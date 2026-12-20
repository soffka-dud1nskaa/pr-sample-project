package org.example;

public class EventThread extends Thread {

    @Override
    public void run() {
        System.out.println("Чётные числа:");

        for (int i = 2; i <= 10; i += 2) {
            System.out.println(i);
        }
    }
}