package org.example;

public class OddRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println("Нечётные числа:");

        for (int i = 1; i <= 9; i += 2) {
            System.out.println(i);
        }
    }
}