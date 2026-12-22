
package model;

public class StockMovement {

    private final String movementId;
    private final Item item;
    private final Direction direction;
    private final int quantity;
    private final String warehouse;

    public StockMovement(
            String movementId,
            Item item,
            Direction direction,
            int quantity,
            String warehouse) {

        if (movementId == null || movementId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Movement ID cannot be empty"
            );
        }

        if (item == null) {
            throw new IllegalArgumentException(
                "Item cannot be null"
            );
        }

        if (direction == null) {
            throw new IllegalArgumentException(
                "Direction cannot be null"
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero"
            );
        }

        if (warehouse == null || warehouse.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Warehouse cannot be empty"
            );
        }

        this.movementId = movementId;
        this.item = item;
        this.direction = direction;
        this.quantity = quantity;
        this.warehouse = warehouse;
    }

    public String getMovementId() {
        return movementId;
    }

    public Item getItem() {
        return item;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getWarehouse() {
        return warehouse;
    }

    @Override
    public String toString() {
        return movementId + " | "
                + item.getSku() + " | "
                + direction + " | "
                + quantity + " | "
                + warehouse;
    }
}
