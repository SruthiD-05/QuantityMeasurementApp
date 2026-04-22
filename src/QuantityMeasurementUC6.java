
public class QuantityMeasurementUC6 {

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1.0, Unit.FEET);
        Quantity q2 = new Quantity(12.0, Unit.INCH);

        // Instance method
        Quantity result1 = q1.add(q2);
        System.out.println("1 ft + 12 in = " + result1);

        // Static method
        Quantity q3 = new Quantity(1.0, Unit.YARD);
        Quantity q4 = new Quantity(1.0, Unit.FEET);

        Quantity result2 = Quantity.add(q3, q4);
        System.out.println("1 yard + 1 ft = " + result2);
    }
}