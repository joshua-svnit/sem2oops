class Invoice {
    String partNumber;
    String partDescription;
    int quantity;
    double pricePerItem;

    Invoice(String partNumber, String partDescription, int quantity, double pricePerItem) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.setQuantity(quantity);
        this.setPricePerItem(pricePerItem);
    }

    
    void setQuantity(int quantity) {
        this.quantity = (quantity > 0) ? quantity : 0;
    }

    void setPricePerItem(double pricePerItem) {
        this.pricePerItem = (pricePerItem > 0.0) ? pricePerItem : 0.0;
    }

    
    String getPartNumber() { return partNumber; }
    String getPartDescription() { return partDescription; }
    int getQuantity() { return quantity; }
    double getPricePerItem() { return pricePerItem; }

    double getInvoiceAmount() {
        return quantity * pricePerItem;
    }
}


class InvoiceTest {
    public static void main(String[] args) {
        Invoice test1 = new Invoice("5678", "pot", 5, 199.99);
        System.out.printf("Item: %s (%s)\nAmount: $%.2f\n", 
            test1.getPartDescription(), test1.getPartNumber(), test1.getInvoiceAmount());
    }
}
