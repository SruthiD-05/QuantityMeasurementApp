public class Quantity {

    private double value;
    private Unit unit;

    public Quantity(double value, Unit unit) {
        if (unit == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid input");
        }
        this.value = value;
        this.unit = unit;
    }

    // Convert to another unit
    public double convertTo(Unit targetUnit) {
        double base = unit.toBase(value);
        return targetUnit.fromBase(base);
    }

    // Equality check
    public boolean equals(Quantity other) {
        double b1 = this.unit.toBase(this.value);
        double b2 = other.unit.toBase(other.value);

        return Math.abs(b1 - b2) < 0.0001;
    }

    // UC6 addition (same unit as first operand)
    public Quantity add(Quantity other) {
        double b1 = unit.toBase(this.value);
        double b2 = other.unit.toBase(other.value);

        double sum = b1 + b2;
        double result = unit.fromBase(sum);

        return new Quantity(result, unit);
    }

    // UC7 addition (explicit target unit)
    public static Quantity add(Quantity q1, Quantity q2, Unit targetUnit) {

        if (q1 == null || q2 == null || targetUnit == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        double b1 = q1.unit.toBase(q1.value);
        double b2 = q2.unit.toBase(q2.value);

        double sum = b1 + b2;
        double result = targetUnit.fromBase(sum);

        return new Quantity(result, targetUnit);
    }

    public String toString() {
        return value + " " + unit;
    }
}