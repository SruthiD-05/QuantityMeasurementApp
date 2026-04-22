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

    // UC6 add (same unit of first operand)
    public Quantity add(Quantity other) {
        double f1 = unit.toFeet(this.value);
        double f2 = other.unit.toFeet(other.value);

        double sumFeet = f1 + f2;
        double result = unit.fromFeet(sumFeet);

        return new Quantity(result, unit);
    }

    // ✅ UC7: ADD WITH TARGET UNIT
    public static Quantity add(Quantity q1, Quantity q2, Unit targetUnit) {

        if (q1 == null || q2 == null || targetUnit == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        // Step 1: convert to base (feet)
        double f1 = q1.unit.toFeet(q1.value);
        double f2 = q2.unit.toFeet(q2.value);

        // Step 2: add
        double sumFeet = f1 + f2;

        // Step 3: convert to target unit
        double result = targetUnit.fromFeet(sumFeet);

        return new Quantity(result, targetUnit);
    }

    public String toString() {
        return value + " " + unit;
    }
}