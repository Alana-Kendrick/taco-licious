package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    public ReceiptWriter() {

    }

    public void saveReceipt(Order order) {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String dateString = LocalDateTime.now().format(dateFormat);
        String path = "./receipts/" + dateString + ".txt";

        //System.out.println(order.toString());

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));
            writer.write(order.receiptString());
            writer.write(String.valueOf(order.getTotal()));

            writer.close();
        } catch (IOException e) {
            System.out.println("Something went wrong!");
        }
    }
}
