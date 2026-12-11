// IDOMA REINHARD
//CIS/SWE/24/008

public final class Money {
    private final long amountInCents;

    public Money(long amountInCents) {
        this.amountInCents = amountInCents;
    }

    public Money add(Money other) {
        return new Money(Math.addExact(amountInCents, other.amountInCents));
    }

    public Money subtract(Money other) {
        return new Money(Math.subtractExact(amountInCents, other.amountInCents));
    }

    public Money multiply(int factor) {
        return new Money(Math.multiplyExact(amountInCents, factor));
    }

    @Override
    public String toString() {
        long wholeUnits = Math.abs(amountInCents / 100);
        long fractionalUnits = Math.abs(amountInCents % 100);

        return (amountInCents < 0 ? "-" : "")
                + wholeUnits
                + "."
                + (fractionalUnits < 10 ? "0" : "")
                + fractionalUnits;
    }
}