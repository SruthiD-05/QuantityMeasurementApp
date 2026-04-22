public class QuantityMeasurementApp {

    // Method to compare two values in feet
    public boolean compareFeet(Double value1, Double value2) {

        if (value1 == null || value2 == null) {
            throw new IllegalArgumentException("Values cannot be null");
        }

        return value1.equals(value2);
    }

    public static void main(String[] args) {

        QuantityMeasurementApp app = new QuantityMeasurementApp();

        Double value1 = 5.0;
        Double value2 = 7.0;

        boolean result = app.compareFeet(value1, value2);

        System.out.println("Are both values equal? " + result);
    }
}