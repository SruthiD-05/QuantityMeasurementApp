public class QuantityMeasurementUC9 {

    public static void main(String[] args) {

        // Equality
        QuantityWeight w1 = new QuantityWeight(1.0, WeightUnit.KG);
        QuantityWeight w2 = new QuantityWeight(1000.0, WeightUnit.GRAM);

        System.out.println("Equal? " + w1.equals(w2));

        // Conversion
        QuantityWeight w3 = new QuantityWeight(2.0, WeightUnit.KG);
        System.out.println("2 kg in pounds = " + w3.convertTo(WeightUnit.POUND));

        // Addition (same unit)
        QuantityWeight w4 = new QuantityWeight(1.0, WeightUnit.KG);
        QuantityWeight w5 = new QuantityWeight(500.0, WeightUnit.GRAM);

        System.out.println("1kg + 500g = " + w4.add(w5));

        // Addition (target unit)
        QuantityWeight result = QuantityWeight.add(w4, w5, WeightUnit.POUND);

        System.out.println("1kg + 500g in pounds = " + result);
    }
}