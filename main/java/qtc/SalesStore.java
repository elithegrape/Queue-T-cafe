package qtc;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

// Saves sales in a text file (no SQL). Each line is: date,cashier,type,items,total
public class SalesStore {
    private static final Path FILE = Paths.get("sales.txt");

    public static void save(String date, String cashier, String type, String items, int total) throws IOException {
        // cashier cannot contain a comma (checked at sign up); items are separated by ;
        String line = String.join(",", date, cashier, type, items, String.valueOf(total));
        Files.write(FILE, Collections.singletonList(line),
                StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static List<String[]> readAll() throws IOException {
        List<String[]> sales = new ArrayList<>();
        if (Files.exists(FILE)) {
            for (String line : Files.readAllLines(FILE, StandardCharsets.UTF_8)) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    sales.add(parts);
                }
            }
        }
        return sales;
    }
}
