package lab5.zad1;

public class Fraction implements FractionInterface {
    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator) {
        setNumerator(numerator);
        setDenominator(denominator);
    }
    @Override
    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }
    @Override
    public void setDenominator(int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может ыбть равен нулю");
        }
        if (denominator < 0) {
            this.numerator = -this.numerator;
            denominator = -denominator;
        }
        this.denominator = denominator;
    }

    @Override
    public double getValue() {
        System.out.println("Вычисляем... ");
        return (double) numerator / denominator;
    }
    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Fraction)) {
            return false;
        }
        Fraction other = (Fraction) obj;

        return numerator == other.numerator
                && denominator == other.denominator;
    }
}
