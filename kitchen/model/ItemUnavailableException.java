package kitchen.model;

public class ItemUnavailableException extends Exception {
    public ItemUnavailableException(String itemName) {
        super(itemName + " is not on the menu");
    }
}