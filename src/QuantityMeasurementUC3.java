public class QuantityMeasurementUC3 {

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1.0, Unit.FEET);
        Quantity q2 = new Quantity(12.0, Unit.INCH);

        System.out.println("UC3 Result: " + q1.equals(q2));
    }
}