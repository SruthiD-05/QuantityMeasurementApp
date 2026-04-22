public class QuantityWeight {

    private double value;
    private WeightUnit unit;

    public QuantityWeight(double value, WeightUnit unit) {
        if (unit == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid input");
        }
        this.value = value;
        this.unit = unit;
    }

    // Convert to another unit
    public QuantityWeight convertTo(WeightUnit targetUnit) {

        double base = unit.toBase(value);
        double result = targetUnit.fromBase(base);

        return new QuantityWeight(result, targetUnit);
    }

    // Equality
    public boolean equals(QuantityWeight other) {

        double b1 = unit.toBase(this.value);
        double b2 = other.unit.toBase(other.value);

        return Math.abs(b1 - b2) < 0.0001;
    }

    // Addition (same unit as first operand)
    public QuantityWeight add(QuantityWeight other) {

        double b1 = unit.toBase(this.value);
        double b2 = other.unit.toBase(other.value);

        double sum = b1 + b2;
        double result = unit.fromBase(sum);

        return new QuantityWeight(result, unit);
    }

    // Addition (target unit)
    public static QuantityWeight add(QuantityWeight q1, QuantityWeight q2, WeightUnit targetUnit) {

        double b1 = q1.unit.toBase(q1.value);
        double b2 = q2.unit.toBase(q2.value);

        double sum = b1 + b2;
        double result = targetUnit.fromBase(sum);

        return new QuantityWeight(result, targetUnit);
    }

    public String toString() {
        return value + " " + unit;
    }
}