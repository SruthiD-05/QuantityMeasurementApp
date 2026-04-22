public class Quantity {

    private double value;
    private Unit unit;

    private static final double INCH_TO_FEET = 1.0 / 12.0;
    private static final double YARD_TO_FEET = 3.0;
    private static final double CM_TO_FEET = 0.393701 / 12.0;

    public Quantity(double value, Unit unit) {

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    private double toFeet() {

        switch (unit) {

            case FEET:
                return value;

            case INCH:
                return value * INCH_TO_FEET;

            case YARD:
                return value * YARD_TO_FEET;

            case CM:
                return value * CM_TO_FEET;

            default:
                throw new IllegalArgumentException("Unsupported unit");
        }
    }

    public boolean equals(Quantity other) {

        if (other == null) return false;

        return Math.abs(this.toFeet() - other.toFeet()) < 0.0001;
    }
}