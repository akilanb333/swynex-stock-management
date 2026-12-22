
package service;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import model.Item;
import model.StockMovement;
import model.Direction;

public class CsvStockProcessor {

    public static int process(
            String inputFile,
            String outputFile) throws IOException {

        List<String> lines = Files.readAllLines(
            Paths.get(inputFile)
        );

        if (lines.isEmpty()) {
            throw new IllegalArgumentException(
                "Input file is empty"
            );
        }

        List<StockMovement> movements = new ArrayList<>();

        Set<String> movementIds = new HashSet<>();

        for (int i = 1; i < lines.size(); i++) {

            String line = lines.get(i);

            if (line.trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Empty row at line " + (i + 1)
                );
            }

            String[] values = line.split(",", -1);

            if (values.length != 5) {
                throw new IllegalArgumentException(
                    "Invalid number of fields at line " + (i + 1)
                );
            }

            String movementId = values[0].trim();
            String sku = values[1].trim();
            String directionText = values[2].trim();
            String quantityText = values[3].trim();
            String warehouse = values[4].trim();

            if (!movementIds.add(movementId)) {
                throw new IllegalArgumentException(
                    "Duplicate movement ID: " + movementId
                );
            }

            Direction direction;

            if (directionText.equalsIgnoreCase("in")) {
                direction = Direction.IN;
            } else if (directionText.equalsIgnoreCase("out")) {
                direction = Direction.OUT;
            } else {
                throw new IllegalArgumentException(
                    "Invalid direction at line " + (i + 1)
                );
            }

            int quantity;

            try {
                quantity = Integer.parseInt(quantityText);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                    "Invalid quantity at line " + (i + 1)
                );
            }

            Item item = new Item(sku);

            StockMovement movement = new StockMovement(
                movementId,
                item,
                direction,
                quantity,
                warehouse
            );

            movements.add(movement);
        }

        if (movements.isEmpty()) {
            throw new IllegalArgumentException(
                "No stock records found"
            );
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(outputFile))) {

            writer.write(
                "movement_id,sku,direction,quantity,warehouse"
            );

            writer.newLine();

            for (StockMovement movement : movements) {

                writer.write(
                    movement.getMovementId() + ","
                    + movement.getItem().getSku() + ","
                    + movement.getDirection().name().toLowerCase() + ","
                    + movement.getQuantity() + ","
                    + movement.getWarehouse()
                );

                writer.newLine();
            }
        }

        return movements.size();
    }
}
