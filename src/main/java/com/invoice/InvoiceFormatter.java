package com.invoice;

import java.text.DecimalFormat;

public class InvoiceFormatter {
    private static final DecimalFormat MONEY_FORMAT = new DecimalFormat("$#,##0.00");
    private static final int LINE_WIDTH = 70;

    public String format(Invoice invoice) {
        StringBuilder sb = new StringBuilder();

        sb.append("I N V O I C E\n\n");

        Customer customer = invoice.getCustomer();
        sb.append(customer.getName()).append("\n");
        sb.append(customer.getAddress().toString()).append("\n\n");

        sb.append(createDivider()).append("\n\n");

        sb.append(String.format("%-30s %5s %10s %10s\n", "Item", "Qty", "Price", "Total"));
        sb.append("\n");

        for (LineItem item : invoice.getLineItems()) {
            Product product = item.getProduct();
            sb.append(String.format("%-30s %5d %10s %10s\n",
                    product.getName(),
                    item.getQuantity(),
                    formatMoney(product.getUnitPrice()),
                    formatMoney(item.getTotal())));
        }

        sb.append("\n").append(createDivider()).append("\n\n");

     
        sb.append(String.format("AMOUNT DUE: %s\n", formatMoney(invoice.getTotal())));

        return sb.toString();
    }

    private String createDivider() {
        return "-".repeat(LINE_WIDTH);
    }

    private String formatMoney(double amount) {
        return MONEY_FORMAT.format(amount);
    }
}
