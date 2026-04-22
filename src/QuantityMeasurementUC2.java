public class QuantityMeasurementUC2 {

    public static boolean compareFeet(Double v1, Double v2) {
        Feet f1 = new Feet(v1);
        Feet f2 = new Feet(v2);
        return f1.equals(f2);
    }

    public static boolean compareInches(Double v1, Double v2) {
        Inches i1 = new Inches(v1);
        Inches i2 = new Inches(v2);
        return i1.equals(i2);
    }

    public static void main(String[] args) {

        Double feet1 = 5.0;
        Double feet2 = 5.0;

        Double inch1 = 12.0;
        Double inch2 = 10.0;

        System.out.println("Feet equal? " + compareFeet(feet1, feet2));
        System.out.println("Inches equal? " + compareInches(inch1, inch2));
    }
}

class Feet {
    private Double value;

    public Feet(Double value) {
        if (value == null)
            throw new IllegalArgumentException("Feet cannot be null");
        this.value = value;
    }

    public boolean equals(Feet other) {
        return this.value.equals(other.value);
    }
}

class Inches {
    private Double value;

    public Inches(Double value) {
        if (value == null)
            throw new IllegalArgumentException("Inches cannot be null");
        this.value = value;
    }

    public boolean equals(Inches other) {
        return this.value.equals(other.value);
    }
}