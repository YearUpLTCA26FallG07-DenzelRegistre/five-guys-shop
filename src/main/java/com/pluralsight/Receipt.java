package com.pluralsight;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private final Order order;

    public Receipt(Order order) {
        this.order = order;
    }

    // text version for printing on screen
    public String buildText() {
        StringBuilder sb = new StringBuilder();
        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        sb.append("=================================\n");
        sb.append("          FIVE GUYS\n");
        sb.append("=================================\n");
        sb.append(date).append("\n");
        sb.append("---------------------------------\n");

        for (Product p : order.getProducts()) {
            sb.append(String.format("%s%n    $%.2f%n", p.getDescription(), p.getPrice()));
        }

        sb.append("---------------------------------\n");
        sb.append(String.format("TOTAL: $%.2f%n", order.getTotal()));
        sb.append("=================================\n");
        sb.append("   Thank you for your order!\n");
        return sb.toString();
    }

    // CSV version saved to the receipts folder
    public void saveCsv() {
        String fileName = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".csv";

        File folder = new File("receipts");
        folder.mkdirs();

        try (FileWriter writer = new FileWriter(new File(folder, fileName))) {
            writer.write("Item,Details,Price\n");

            for (Product p : order.getProducts()) {
                String[] lines = p.getDescription().split("\\R");
                String item = lines[0].trim();

                StringBuilder details = new StringBuilder();
                for (int i = 1; i < lines.length; i++) {
                    if (i > 1) details.append("; ");
                    details.append(lines[i].trim());
                }

                writer.write(csvEscape(item) + ","
                        + csvEscape(details.toString()) + ","
                        + p.getPrice().setScale(2, RoundingMode.HALF_UP).toPlainString() + "\n");
            }

            writer.write("TOTAL,,"
                    + order.getTotal().setScale(2, RoundingMode.HALF_UP).toPlainString() + "\n");

            System.out.println("Receipt saved to receipts/" + fileName);
        } catch (IOException e) {
            System.out.println("Could not save receipt: " + e.getMessage());
        }
    }

    private String csvEscape(String text) {
        if (text.contains(",") || text.contains("\"") || text.contains("\n")) {
            return "\"" + text.replace("\"", "\"\"") + "\"";
        }
        return text;
    }
}
