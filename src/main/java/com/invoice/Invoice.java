package com.invoice;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private Customer customer;
    private List<LineItem> lineItems;

    public Invoice(Customer customer) {
        this.customer = customer;
        this.lineItems = new ArrayList<>();
    }

    public void addLineItem(LineItem lineItem) {
        lineItems.add(lineItem);
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<LineItem> getLineItems() {
        return lineItems;
    }

    public double getTotal() {
        double total = 0.0;
        for (LineItem item : lineItems) {
            total += item.getTotal();
        }
        return total;
    }
}
