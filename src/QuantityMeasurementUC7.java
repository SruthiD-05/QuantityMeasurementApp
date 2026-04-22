public class QuantityMeasurementUC7 {

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1.0, Unit.FEET);
        Quantity q2 = new Quantity(12.0, Unit.INCH);

        // Target unit = YARD
        Quantity result = Quantity.add(q1, q2, Unit.YARD);

        System.out.println("1 ft + 12 in in YARD = " + result);

        // Another example
        Quantity q3 = new Quantity(100.0, Unit.CM);
        Quantity q4 = new Quantity(1.0, Unit.FEET);

        Quantity result2 = Quantity.add(q3, q4, Unit.INCH);

        System.out.println("100 cm + 1 ft in INCH = " + result2);
    }
}