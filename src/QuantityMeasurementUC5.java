public class QuantityMeasurementUC5 {

    public static void main(String[] args) {

        // Instance method conversion
        Quantity q = new Quantity(1.0, Unit.FEET);
        double inches = q.convertTo(Unit.INCH);
        System.out.println("1 foot = " + inches + " inches");

        // Static method conversion
        double yards = Quantity.convert(6.0, Unit.FEET, Unit.YARD);
        System.out.println("6 feet = " + yards + " yards");

        double cm = Quantity.convert(1.0, Unit.INCH, Unit.CM);
        System.out.println("1 inch = " + cm + " cm");
    }
}