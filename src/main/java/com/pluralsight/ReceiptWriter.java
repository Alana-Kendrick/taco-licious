package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ReceiptWriter {
    public ReceiptWriter() {

    }

    public void saveReceipt(Order order) {
        String path = "taco.licious/receipts/";
        LocalDateTime today = LocalDateTime.now();
        path = path + today + ".txt";

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));
            writer.write(order.toString());
            writer.write(String.valueOf(order.getTotal()));

            writer.close();
        } catch (IOException e) {
            System.out.println("Something went wrong!");
        }
    }
}
