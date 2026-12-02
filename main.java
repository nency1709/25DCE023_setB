
package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) {

        DaySales sales = new DaySales();

        String[] dineItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };

        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };

        Counter[] counters = {
            new DineInCounter(dineItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(
                counters[i], counters[i].getName()
            );

            threads[i].start();
        }

        try {
            for (Thread t : threads) {
                t.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("---- Day summary ----");

        int totalRejected = 0;

        for (Counter c : counters) {

            System.out.println(
                c.getName() + ": " +
                c.getBills() + " bill(s), " +
                c.getRejected() + " rejected, Rs. " +
                c.getAmount()
            );

            totalRejected += c.getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());

        System.out.println("Rejected: " + totalRejected);

        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
