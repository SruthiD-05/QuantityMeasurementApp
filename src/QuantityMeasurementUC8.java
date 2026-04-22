public class QuantityMeasurementUC8 {

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1.0, Unit.FEET);
        Quantity q2 = new Quantity(12.0, Unit.INCH);

        // Equality
        System.out.println("Equal? " + q1.equals(q2));

        // Conversion
        System.out.println("1 foot in inches = " + q1.convertTo(Unit.INCH));

        // Addition (same unit)
        System.out.println("1 ft + 12 in = " + q1.add(q2));

        // Addition (target unit)
        System.out.println("Result in YARD = " + Quantity.add(q1, q2, Unit.YARD));
    }
}