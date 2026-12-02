package kitchen.model;

public class DaySales {
    private int numberOfBillsIssued;
    private int totalAmountOfDay;

    public DaySales() {
        numberOfBillsIssued = 0;
        totalAmountOfDay = 0;
    }

    public synchronized int issueBill(int amount) {
        numberOfBillsIssued++;
        totalAmountOfDay += amount;
        return numberOfBillsIssued;
    }

    public synchronized int getTotal() {
        return totalAmountOfDay;
    }

    public synchronized int getBillCount() {
        return numberOfBillsIssued;
    }
}