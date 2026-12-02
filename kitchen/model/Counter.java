package kitchen.model;

public abstract class Counter implements Runnable {
    protected int countOfBills;
    protected int itemsRejected;
    protected int amountCollected;
    protected String counterName;
    protected String[] items;
    protected DaySales daySales;

    public Counter(String counterName, String[] items, DaySales daySales) {
        this.counterName = counterName;
        this.items = items;
        this.daySales = daySales;
    }

    public String getName() {
        return counterName;
    }

    public int getBills() {
        return countOfBills;
    }

    public int getRejected() {
        return itemsRejected;
    }

    public int getAmount() {
        return amountCollected;
    }

    @Override
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge();
                Thread.sleep(50);
                int billNo = daySales.issueBill(price);
                countOfBills++;
                amountCollected += price;
                System.out.println(String.format("B%02d", billNo) + " " + counterName + " " + item + " Rs. " + price);
            } catch (ItemUnavailableException e) {
                itemsRejected++;
                System.out.println(counterName + " rejected: " + e.getMessage());
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }
    }

    protected abstract int extraCharge();
}