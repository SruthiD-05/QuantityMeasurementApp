public enum WeightUnit {

    KG(1.0),
    GRAM(1.0 / 1000.0),
    POUND(0.453592);

    private final double toBaseFactor; // base = KG

    WeightUnit(double toBaseFactor) {
        this.toBaseFactor = toBaseFactor;
    }

    // Convert to base (kg)
    public double toBase(double value) {
        return value * toBaseFactor;
    }

    // Convert from base (kg)
    public double fromBase(double baseValue) {
        return baseValue / toBaseFactor;
    }
}