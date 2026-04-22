public class QuantityMeasurementUC4 {

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1.0, Unit.YARD);
        Quantity q2 = new Quantity(3.0, Unit.FEET);

        Quantity q3 = new Quantity(2.54, Unit.CM);
        Quantity q4 = new Quantity(1.0, Unit.INCH);

        System.out.println("1 yard == 3 feet → " + q1.equals(q2));
        System.out.println("2.54 cm == 1 inch → " + q3.equals(q4));
    }
}