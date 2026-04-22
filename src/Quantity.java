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
        double feet = unit.toFeet(value);
        return targetUnit.fromFeet(feet);
    }

    // Static conversion
    public static double convert(double value, Unit source, Unit target) {
        double feet = source.toFeet(value);
        return target.fromFeet(feet);
    }

    // ✅ UC6: ADD METHOD (INSTANCE)
    public Quantity add(Quantity other) {

        if (other == null) {
            throw new IllegalArgumentException("Other quantity cannot be null");
        }

        // Step 1: convert both to base (feet)
        double f1 = this.unit.toFeet(this.value);
        double f2 = other.unit.toFeet(other.value);

        // Step 2: add
        double sumFeet = f1 + f2;

        // Step 3: convert back to unit of first operand
        double resultValue = this.unit.fromFeet(sumFeet);

        return new Quantity(resultValue, this.unit);
    }

    // Optional static add (as per UC description)
    public static Quantity add(Quantity q1, Quantity q2) {

        if (q1 == null || q2 == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        double f1 = q1.unit.toFeet(q1.value);
        double f2 = q2.unit.toFeet(q2.value);

        double sumFeet = f1 + f2;

        double result = q1.unit.fromFeet(sumFeet);

        return new Quantity(result, q1.unit);
    }

    // Equality
    public boolean equals(Quantity other) {
        double f1 = unit.toFeet(value);
        double f2 = other.unit.toFeet(other.value);
        return Math.abs(f1 - f2) < 0.0001;
    }

    public String toString() {
        return value + " " + unit;
    }
}