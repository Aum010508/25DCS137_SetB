package kitchen.app;
import kitchen.model.*;

public class Main {
    public static void main(String[] args) {
        DaySales wednesdaySales = new DaySales();

        String[] dineInItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] counters = {
            new DineInCounter(dineInItems, wednesdaySales),
            new OnlineCounter(onlineItems, wednesdaySales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }

        int totalRejected = 0;
        System.out.println("===Day summary===");
        for (Counter c : counters) {
            totalRejected += c.getRejected();
            System.out.println(c.getName() + ": " + c.getBills() + " bill(s), " + c.getRejected() + " rejected, Rs. " + c.getAmount());
        }
        System.out.println("Total bills: " + wednesdaySales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + wednesdaySales.getTotal());
    }
}