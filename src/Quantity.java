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

    // Convert this quantity to another unit
    public double convertTo(Unit targetUnit) {

        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        // Step 1: convert to base (feet)
        double valueInFeet = unit.toFeet(value);

        // Step 2: convert to target
        return targetUnit.fromFeet(valueInFeet);
    }

    // Static conversion (as per UC5 description)
    public static double convert(double value, Unit source, Unit target) {

        if (!Double.isFinite(value) || source == null || target == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        double feet = source.toFeet(value);
        return target.fromFeet(feet);
    }

    // Equality (still works from UC4)
    public boolean equals(Quantity other) {
        if (other == null) return false;

        double f1 = unit.toFeet(value);
        double f2 = other.unit.toFeet(other.value);

        return Math.abs(f1 - f2) < 0.0001;
    }
}