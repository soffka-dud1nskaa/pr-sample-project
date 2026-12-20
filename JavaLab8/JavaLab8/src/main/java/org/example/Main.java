package org.example;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Thread evenThread = new EventThread();
        Thread oddThread = new Thread(new OddRunnable());

        evenThread.start();
        oddThread.start();

        evenThread.join();
        oddThread.join();

        System.out.println("Оба потока завершили работу.");
    }
}