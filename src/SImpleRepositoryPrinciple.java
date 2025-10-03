import java.util.List;

class Item {
    public double price;

    public Item(double price) {
        this.price = price;
    }
}

class Invoice {
    private int id;
    private List<Item> items;
    private double taxRate;

    public Invoice(int id, List<Item> items, double taxRate) {
        this.id = id;
        this.items = items;
        this.taxRate = taxRate;
    }

    public int getId() {
        return id;
    }

    public List<Item> getItems() {
        return items;
    }

    public double getTaxRate() {
        return taxRate;
    }
}

class InvoiceCalculator {
    public double calculateTotal(Invoice invoice) {
        double subTotal = 0;
        for (Item item : invoice.getItems()) {
            subTotal += item.price;
        }
        double total = subTotal + (subTotal * invoice.getTaxRate());
        System.out.println("========================");
        System.out.println("счет № " + invoice.getId());
        System.out.println("без налога: " + subTotal);
        System.out.println("налог: " + (subTotal * invoice.getTaxRate()));
        System.out.println("итого к оплате: " + total);
        return total;
    }
}

class InvoiceRepository {
    public void saveToDatabase(Invoice invoice) {
        System.out.println("========================");
        System.out.println("счет № " + invoice.getId() + " сохранён в базе");
    }
}