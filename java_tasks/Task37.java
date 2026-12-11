// Create an immutable class Money (final fields, no setters) with add(Money) returning a new object. Override equals() and hashCode(), and demonstrate the difference between == and equals().
final class Money {
    private final long amount;
    private final String currency;

    Money(long amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    long getAmount() {
        return amount;
    }

    String getCurrency() {
        return currency;
    }

    Money add(Money other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currencies do not match");
        }
        return new Money(amount + other.amount, currency);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money)) return false;
        Money m = (Money) o;
        return amount == m.amount && currency.equals(m.currency);
    }

    @Override
    public int hashCode() {
        return 31 * Long.hashCode(amount) + currency.hashCode();
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}

public class Task37 {
    public static void main(String[] args) {
        Money a = new Money(100, "PKR");
        Money b = new Money(50, "PKR");
        Money c = a.add(b);
        System.out.println("a = " + a + ", b = " + b + ", a + b = " + c);

        Money x = new Money(150, "PKR");
        System.out.println("c == x : " + (c == x));
        System.out.println("c.equals(x) : " + c.equals(x));
        System.out.println("Same hashCode: " + (c.hashCode() == x.hashCode()));

        Money y = x;
        System.out.println("x == y : " + (x == y));
        System.out.println("a is still " + a);
    }
}
