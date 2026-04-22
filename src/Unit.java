public enum Unit {

    FEET(1.0),
    INCH(1.0 / 12.0),
    YARD(3.0),
    CM(0.393701 / 12.0);

    private final double toBaseFactor; // base = FEET

    Unit(double toBaseFactor) {
        this.toBaseFactor = toBaseFactor;
    }

    // Convert to base unit (feet)
    public double toBase(double value) {
        return value * toBaseFactor;
    }

    // Convert from base unit (feet)
    public double fromBase(double baseValue) {
        return baseValue / toBaseFactor;
    }
}