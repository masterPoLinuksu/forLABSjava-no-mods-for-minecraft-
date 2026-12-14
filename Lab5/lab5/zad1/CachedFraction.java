package lab5.zad1;

public class CachedFraction implements FractionInterface {
    private Fraction fraction;
    private Double cache;

    public CachedFraction(Fraction fraction) {
        this.fraction = fraction;
    }
    @Override
    public double getValue() {
        if (cache == null) {
            cache = fraction.getValue();
        }
        return cache;
    }

    @Override
    public void setNumerator(int numerator) { //если изменится числитель
        fraction.setNumerator(numerator);
        cache = null;
    }
    @Override
    public void setDenominator(int denominator) { //если изменится знаменатель
        fraction.setDenominator(denominator);
        cache = null;
    }

    @Override
    public String toString() {
        return fraction.toString();
    }

}






