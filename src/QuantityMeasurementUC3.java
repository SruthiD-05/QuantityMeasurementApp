public class QuantityMeasurementUC3 {

    public static void main(String[] args) {

        // Create quantities with unit type
        Quantity q1 = new Quantity(1.0, Unit.FEET);
        Quantity q2 = new Quantity(12.0, Unit.INCH);

        // Compare
        boolean result = q1.equals(q2);

        System.out.println("Are quantities equal? " + result);
    }
}

// Enum for unit types
enum Unit {
    FEET, INCH
}

// Generic Quantity class
class Quantity {

    private double value;
    private Unit unit;

    // Conversion constants
    private static final double INCH_TO_FEET = 1.0 / 12.0;

    public Quantity(double value, Unit unit) {

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    // Convert to base unit (feet)
    private double toFeet() {

        switch (unit) {
            case FEET:
                return value;

            case INCH:
                return value * INCH_TO_FEET;

            default:
                throw new IllegalArgumentException("Unsupported unit");
        }
    }

    // Compare after conversion
    public boolean equals(Quantity other) {

        if (other == null) {
            return false;
        }

        return Math.abs(this.toFeet() - other.toFeet()) < 0.0001;
    }
}