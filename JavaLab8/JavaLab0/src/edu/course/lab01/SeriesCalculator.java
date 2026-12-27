package edu.course.lab01;

public class SeriesCalculator {

    public static void calculate() {

        double sum = 0.0;
        double epsilon = 1e-6;

        int n = 2;
        int lastN = 0;
        int count = 0;

        while (true) {

            double term = 1.0 / (n * n + n - 2);

            if (Math.abs(term) < epsilon) {
                break;
            }

            sum += term;

            lastN = n;
            count++;

            n++;
        }

        System.out.println("Сумма ряда: " + sum);
        System.out.println("Последний добавленный n: " + lastN);
        System.out.println("Количество членов: " + count);
    }
}